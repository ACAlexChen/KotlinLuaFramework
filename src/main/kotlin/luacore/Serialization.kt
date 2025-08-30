package net.ac_official.luaframework.luacore

import net.ac_official.luaframework.luacore.serialization.Json
import org.luaj.vm2.LuaTable
import org.luaj.vm2.LuaValue

class Serialization {
  val luaTable: LuaTable = LuaValue.tableOf()

  init {
    luaTable.set("json", Json().luaTable)
  }
}
