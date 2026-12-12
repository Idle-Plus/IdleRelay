package dev.uraxys.idleclient.network

import dev.uraxys.idleclient.network.types.NetworkMessage
import dev.uraxys.idleclient.network.types.generated.PacketRegistry
import dev.uraxys.idleclient.utils.utils.Common
import dev.uraxys.idleclient.utils.utils.LogUtils

object PacketManager {

	private val log = LogUtils.create(PacketManager::class)

	/**
	 * Decodes the given payload string into a [NetworkMessage].
	 */
	fun decode(id: Int, payload: String): NetworkMessage? {
		val packetClass = PacketRegistry.PACKETS[id] ?: return null
		return Common.RELAY_INBOUND_NETWORK_JSON.readValue(payload, packetClass)
	}

	/**
	 * Fills in default values omitted by the server. Any invalid packets are returned unchanged.
	 */
	fun rehydrate(payload: String): String {
		var id: Int? = null
		try {
			id = Common.JSON.readTree(payload)?.get("MsgType")?.asInt()
			val packet = id?.let { decode(it, payload) }
			if (packet != null) return Common.RELAY_OUTBOUND_NETWORK_JSON.writeValueAsString(packet)

			log.warn("No packet class for packet $id, forwarding it as it is.")
		} catch (e: Exception) {
			log.error("Failed to decode packet $id, forwarding it as it is.", e)
		}

		return payload
	}
}
