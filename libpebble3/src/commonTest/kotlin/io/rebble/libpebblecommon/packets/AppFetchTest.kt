package io.rebble.libpebblecommon.packets

import kotlin.test.Test
import kotlin.test.assertContentEquals

internal class AppFetchTest {
    @Test
    fun noDataUsesItsOwnWireStatus() {
        val response = AppFetchResponse(AppFetchResponseStatus.NO_DATA).serialize()

        assertContentEquals(byteArrayOf(0x01, 0x04), response.toByteArray().takeLast(2).toByteArray())
    }
}
