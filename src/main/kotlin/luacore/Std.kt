package net.ac_official.luaframework.luacore

import net.ac_official.luaframework.LuaFramework
import org.luaj.vm2.LuaValue
import org.luaj.vm2.LuaTable
import org.luaj.vm2.lib.ZeroArgFunction

class Std {
  val luaTable: LuaTable = LuaValue.tableOf()
  init {
    luaTable.set("version", "0.0.1")
    luaTable.set("serialization", Serialization().luaTable)
  }

}
