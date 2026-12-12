package dev.uraxys.idleclient.network.types

import com.fasterxml.jackson.annotation.JsonProperty

abstract class NetworkMessage {
	@JsonProperty("MsgType")
	var msgType: Int = 0

	@JsonProperty("OriginServerId")
	var originServerId: String? = null
}
