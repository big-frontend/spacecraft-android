package com.electrolytej

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.junit.After
import org.junit.Before
import org.junit.Test

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see [Testing documentation](http://d.android.com/tools/testing)
 */
class AsyncTaskTest {
    @Before
    fun setup() {
    }

    @Test
    fun testAsyncTask() {
        CoroutineScope(Dispatchers.Main).launch {
            println("execute b")
            val b = withContext(Dispatchers.IO) {
                println("execute c")

            }
            println("execute d")
        }
        println("execute a")
    }


    @After
    fun tearDown() {
    }
}
