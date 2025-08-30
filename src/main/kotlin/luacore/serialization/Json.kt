package net.ac_official.luaframework.luacore.serialization

import kotlinx.serialization.ExperimentalSerializationApi
import org.luaj.vm2.LuaTable
import org.luaj.vm2.LuaValue
import org.luaj.vm2.lib.OneArgFunction
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObjectBuilder
import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject


class Json {
  val luaTable: LuaTable = LuaValue.tableOf()

  init {
    luaTable.set("stringify", object : OneArgFunction() {
      override fun call(p0: LuaValue): LuaValue {
        return when {
          p0.isnil() -> valueOf("null")
          p0.isboolean() -> valueOf(p0.checkboolean().toString())
          p0.isstring() -> valueOf(p0.checkjstring())
          p0.isnumber() -> if (p0.isint()) {
            valueOf(p0.checkint().toString())
          } else {
            valueOf(p0.checkdouble().toString())
          }
          p0.istable() -> {
            val table = p0.checktable()
            val map = luaTableToKotlinMap(table)
            val str = serializeDynamicMap(map)
            valueOf(str)
          }

          else -> throw Exception()
        }
      }
    })
  }

  companion object {
    fun luaValueToKotlinValue(lv: LuaValue): Any? {
      with(lv) {
        return when {
          isnil() -> null
          isboolean() -> checkboolean()
          isnumber() -> if (isint()) {
            checkint()
          } else {
            checkdouble()
          }
          isstring() -> checkjstring()
          else -> throw Exception()
        }
      }
    }

    fun luaValueToKotlinString(lv: LuaValue): String {
      with(lv) {
        return when {
          isnil() -> "nil"
          isboolean() -> checkboolean().toString()
          isnumber() -> if (isint()) {
            checkint().toString()
          } else {
            checkdouble().toString()
          }
          isstring() -> {
            checkjstring()
          }
          else -> throw Exception()
        }
      }
    }

    fun luaTableToKotlinMap(lt: LuaTable): MutableMap<String, Any?> {
      with(lt) {
        val map = mutableMapOf<String, Any?>()
        val keys = keys()
        for (key in keys) {
          val value = lt[key]
          val k = luaValueToKotlinString(key)
          if (value.istable()) {
            map[k] = luaTableToKotlinMap(value.checktable())
          } else {
            map[k] = luaValueToKotlinValue(value)
          }
        }
        return map
      }
    }
  }

  @OptIn(ExperimentalSerializationApi::class)
  fun serializeDynamicMap(data: Map<String, Any?>): String {
    val jsonObject = buildJsonObject {
      fun valuePutter(builder: JsonObjectBuilder, data: Map<String, Any?>) {
        with(builder) {
          data.forEach { (k, v) ->
            when (v) {
              is String -> put(k, v)
              is Number -> put(k, v)
              is Boolean -> put(k, v)
              null -> put(k, null)
              is List<*> -> {
                putJsonArray(k) {
                  v.forEach {
                    when (it) {
                      is String -> add(it)
                      is Number -> add(it)
                      is Boolean -> add(it)
                      null -> add(null)
                      else -> add(it.toString())
                    }
                  }
                }
              }
              is Map<*, *> -> {
                val stringKeyMap = mutableMapOf<String, Any?>()
                v.forEach { (k, v) ->
                  k?.let {
                    stringKeyMap[it.toString()] = v
                  }
                }
                putJsonObject(k) {
                  valuePutter(this, stringKeyMap)
                }
              }
            }
          }
        }
      }

      valuePutter(this, data)
    }
    return Json.encodeToString(jsonObject)
  }

}

