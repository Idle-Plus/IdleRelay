// Automatically generated file, do not edit manually.
package dev.uraxys.idleclient.network.types.generated.data

import com.fasterxml.jackson.annotation.JsonProperty
import dev.uraxys.idleclient.network.types.generated.enums.Skill
import dev.uraxys.idleclient.network.types.generated.enums.TaskType

data class TaskQueueState(
	@JsonProperty("Entries")
	val entries: List<TaskQueueEntry>? = null,
	@JsonProperty("Running")
	val running: Boolean = false,
	@JsonProperty("Interrupted")
	val interrupted: Boolean = false,
	@JsonProperty("BackupTaskType")
	val backupTaskType: TaskType = TaskType.None,
	@JsonProperty("BackupTaskId")
	val backupTaskId: Int = 0,
	@JsonProperty("PetBackupSkill")
	val petBackupSkill: Skill = Skill.None,
	@JsonProperty("PetBackupTaskId")
	val petBackupTaskId: Int = 0,
	@JsonProperty("NextEntryId")
	val nextEntryId: Int = 0,
	@JsonProperty("HandOffPending")
	val handOffPending: Boolean = false,
	@JsonProperty("PendingTaskType")
	val pendingTaskType: TaskType = TaskType.None,
	@JsonProperty("PendingTaskId")
	val pendingTaskId: Int = 0,
	@JsonProperty("PendingEndReason")
	val pendingEndReason: Short = 0,
	@JsonProperty("StoppedByDeath")
	val stoppedByDeath: Boolean = false,
)
