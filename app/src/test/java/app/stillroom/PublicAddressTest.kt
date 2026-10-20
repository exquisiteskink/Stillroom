package app.stillroom

import app.stillroom.data.isPublicAddress
import java.net.InetAddress
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PublicAddressTest {
    @Test fun rejectsPrivateCgnatAndCompatibleIpv6() {
        for (text in listOf("10.0.0.1", "127.0.0.1", "100.64.0.1", "169.254.1.1", "172.16.0.1", "192.168.1.1", "198.18.0.1", "::127.0.0.1", "::ffff:127.0.0.1", "fc00::1", "fe80::1", "2001:db8::1", "2002::1")) {
            assertFalse(text, isPublicAddress(InetAddress.getByName(text)))
        }
    }

    @Test fun acceptsOrdinaryGlobalAddresses() {
        assertTrue(isPublicAddress(InetAddress.getByName("1.1.1.1")))
        assertTrue(isPublicAddress(InetAddress.getByName("2606:4700:4700::1111")))
    }
}
