package com.example.checkdebugprobes

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class CheckDebugProbesTest {
  @Test
  fun testIsDebugProbesInstalled() {
    assertEquals(true, isDebugProbesInstalled())
  }
}
