package net.ac_official.luaframework

import java.io.File

fun main() {
  val luaF = LuaFramework()
  val testLua = File("lua/test/main.lua").readText()
  val res = luaF.run(testLua)
}

