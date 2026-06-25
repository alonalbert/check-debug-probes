package com.example.checkdebugprobes

import kotlinx.coroutines.CoroutineScope

private const val DEBUG_PROBES_CLASS_NAME = "kotlinx.coroutines.debug.internal.DebugProbesImpl"
private const val INSTANCE_FIELD_NAME = "INSTANCE"
private const val IS_INSTALLED_METHOD_NAME = "isInstalled\$kotlinx_coroutines_debug"

fun isDebugProbesInstalled(): Boolean? {
  val classLoader = CoroutineScope::class.java.classLoader!!
  val debugProbes = classLoader.loadClass(DEBUG_PROBES_CLASS_NAME)
  val instance = debugProbes.getDeclaredField(INSTANCE_FIELD_NAME).get(null)
  return debugProbes.getDeclaredMethod(IS_INSTALLED_METHOD_NAME).invoke(instance) as Boolean?
}
