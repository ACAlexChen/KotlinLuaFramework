package net.ac_official.luaframework

import net.ac_official.luaframework.luacore.Std
import org.luaj.vm2.Globals
import org.luaj.vm2.LuaValue
import org.luaj.vm2.lib.jse.JsePlatform

class LuaFramework {
  companion object {
    const val VERSION = "0.0.1"
  }

  val globals: Globals = JsePlatform.standardGlobals()

  init {
    globals["std"] = Std().luaTable
  }

  fun run(code: String): LuaValue = globals.load(code).call()
}

