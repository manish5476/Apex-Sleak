package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** Mirrors Angular [NoteService] (`notes.service.ts`). */
class NotesApiService(@PublishedApi internal val api: ApexRemoteApi) {
    @PublishedApi internal val b = ApexApiPaths.Notes.BASE

    suspend inline fun <reified T> uploadMedia(body: Any) = api.post<T>("$b/upload", body)
    suspend inline fun <reified T> searchNotes(query: String) = api.get<T>("$b/search", mapOf("q" to query))
    suspend inline fun <reified T> getKnowledgeGraph() = api.get<T>("$b/graph/network")
    suspend inline fun <reified T> getHeatMapData(params: Map<String, String?> = emptyMap()) = api.get<T>("$b/analytics/heatmap", params)
    suspend inline fun <reified T> getNoteAnalytics(period: String = "month") = api.get<T>("$b/analytics/summary", mapOf("period" to period))
    suspend inline fun <reified T> getNoteStatistics() = api.get<T>("$b/stats/summary")
    suspend inline fun <reified T> getRecentActivity(limit: Int = 20) = api.get<T>("$b/activity/recent", mapOf("limit" to limit.toString()))
    suspend inline fun <reified T> getCalendarView(params: Map<String, String?>) = api.get<T>("$b/calendar/view", params)
    suspend inline fun <reified T> getNotesForMonth(year: Int, month: Int) =
        api.get<T>("$b/calendar/monthly", mapOf("year" to year.toString(), "month" to month.toString()))
    suspend inline fun <reified T> exportNoteData(params: Map<String, String?>) = api.get<T>("$b/export/data", params)
    suspend inline fun <reified T> exportAllUserNotes(format: String) = api.get<T>("$b/export/all", mapOf("format" to format))
    suspend inline fun <reified T> createTemplate(body: Any) = api.post<T>("$b/templates", body)
    suspend inline fun <reified T> getTemplates() = api.get<T>("$b/templates")
    suspend inline fun <reified T> createFromTemplate(templateId: String) = api.post<T>("$b/templates/$templateId/create")
    suspend inline fun <reified T> updateTemplate(templateId: String, body: Any) = api.patch<T>("$b/templates/$templateId", body)
    suspend inline fun <reified T> deleteTemplate(templateId: String) = api.delete<T>("$b/templates/$templateId")
    suspend inline fun <reified T> bulkUpdateNotes(body: Any) = api.patch<T>("$b/bulk/update", body)
    suspend inline fun <reified T> bulkDeleteNotes(body: Any) = api.delete<T>("$b/bulk/delete", body)
    suspend inline fun <reified T> getTrashBin() = api.get<T>("$b/trash/bin")
    suspend inline fun <reified T> restoreFromTrash(id: String) = api.post<T>("$b/trash/$id/restore")
    suspend inline fun <reified T> emptyTrash() = api.delete<T>("$b/trash/empty")
    suspend inline fun <reified T> createMeeting(body: Any) = api.post<T>("$b/meetings", body)
    suspend inline fun <reified T> getUserMeetings(params: Map<String, String?> = emptyMap()) = api.get<T>("$b/meetings", params)
    suspend inline fun <reified T> getMeetingById(meetingId: String) = api.get<T>("$b/meetings/$meetingId")
    suspend inline fun <reified T> updateMeeting(meetingId: String, body: Any) = api.patch<T>("$b/meetings/$meetingId", body)
    suspend inline fun <reified T> cancelMeeting(meetingId: String) = api.delete<T>("$b/meetings/$meetingId/cancel")
    suspend inline fun <reified T> rsvpToMeeting(meetingId: String, response: String) = api.post<T>("$b/meetings/$meetingId/rsvp", mapOf("response" to response))
    suspend inline fun <reified T> joinMeeting(meetingId: String) = api.post<T>("$b/meetings/$meetingId/join")
    suspend inline fun <reified T> leaveMeeting(meetingId: String) = api.post<T>("$b/meetings/$meetingId/leave")
    suspend inline fun <reified T> addParticipants(meetingId: String, body: Any) = api.post<T>("$b/meetings/$meetingId/participants", body)
    suspend inline fun <reified T> removeParticipant(meetingId: String, userId: String) = api.delete<T>("$b/meetings/$meetingId/participants/$userId")
    suspend inline fun <reified T> addActionItem(meetingId: String, body: Any) = api.post<T>("$b/meetings/$meetingId/action-items", body)
    suspend inline fun <reified T> convertActionItemToTask(meetingId: String, actionItemId: String) =
        api.post<T>("$b/meetings/$meetingId/action-items/$actionItemId/convert")
    suspend inline fun <reified T> createPoll(meetingId: String, body: Any) = api.post<T>("$b/meetings/$meetingId/polls", body)
    suspend inline fun <reified T> votePoll(meetingId: String, pollId: String, optionId: String) =
        api.post<T>("$b/meetings/$meetingId/polls/$pollId/vote", mapOf("optionId" to optionId))
    suspend inline fun <reified T> getMeetingAnalytics() = api.get<T>("$b/meetings/analytics/summary")
    suspend inline fun <reified T> getSharedNotesWithMe() = api.get<T>("$b/shared/with-me")
    suspend inline fun <reified T> getNotesSharedByMe() = api.get<T>("$b/shared/by-me")
    suspend inline fun <reified T> getAllOrganizationNotes(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Notes.organizationAll(), params)
    suspend inline fun <reified T> getNotes(params: Map<String, String?> = emptyMap()) = api.get<T>(b, params)
    suspend inline fun <reified T> createNote(body: Any) = api.post<T>(b, body)
    suspend inline fun <reified T> getComments(id: String) = api.get<T>("$b/$id/comments")
    suspend inline fun <reified T> addComment(id: String, content: String) = api.post<T>("$b/$id/comments", mapOf("content" to content))
    suspend inline fun <reified T> deleteComment(id: String, commentId: String) = api.delete<T>("$b/$id/comments/$commentId")
    suspend inline fun <reified T> reactToComment(id: String, commentId: String, reaction: String) =
        api.post<T>("$b/$id/comments/$commentId/react", mapOf("reaction" to reaction))
    suspend inline fun <reified T> assignUsers(id: String, body: Any) = api.post<T>("$b/$id/assign", body)
    suspend inline fun <reified T> updateAssignmentStatus(id: String, status: String) =
        api.patch<T>("$b/$id/assignment-status", mapOf("status" to status))
    suspend inline fun <reified T> addChecklistItem(noteId: String, title: String) = api.post<T>("$b/$noteId/checklist", mapOf("title" to title))
    suspend inline fun <reified T> toggleChecklistItem(noteId: String, subtaskId: String, completed: Boolean) =
        api.patch<T>("$b/$noteId/checklist/$subtaskId", mapOf("completed" to completed))
    suspend inline fun <reified T> removeChecklistItem(noteId: String, subtaskId: String) =
        api.delete<T>("$b/$noteId/checklist/$subtaskId")
    suspend inline fun <reified T> logTime(id: String, body: Any) = api.post<T>("$b/$id/time-log", body)
    suspend inline fun <reified T> shareNote(id: String, body: Any) = api.post<T>("$b/$id/share", body)
    suspend inline fun <reified T> updateSharePermissions(id: String, userId: String, permission: String) =
        api.patch<T>("$b/$id/share/permissions", mapOf("userId" to userId, "permission" to permission))
    suspend inline fun <reified T> removeUserFromSharedNote(id: String, userId: String) = api.delete<T>("$b/$id/share/$userId")
    suspend inline fun <reified T> linkNote(sourceNoteId: String, targetNoteId: String) =
        api.post<T>("$b/$sourceNoteId/link", mapOf("targetNoteId" to targetNoteId))
    suspend inline fun <reified T> unlinkNote(sourceNoteId: String, targetNoteId: String) =
        api.post<T>("$b/$sourceNoteId/unlink", mapOf("targetNoteId" to targetNoteId))
    suspend inline fun <reified T> convertToTask(id: String, body: Any) = api.post<T>("$b/$id/convert-to-task", body)
    suspend inline fun <reified T> duplicateNote(id: String) = api.post<T>("$b/$id/duplicate")
    suspend inline fun <reified T> togglePinNote(id: String) = api.patch<T>("$b/$id/pin")
    suspend inline fun <reified T> archiveNote(id: String) = api.patch<T>("$b/$id/archive")
    suspend inline fun <reified T> restoreNote(id: String) = api.patch<T>("$b/$id/restore")
    suspend inline fun <reified T> getNoteHistory(id: String) = api.get<T>("$b/$id/history")
    suspend inline fun <reified T> hardDeleteNote(id: String) = api.delete<T>("$b/$id/permanent")
    suspend inline fun <reified T> getNoteById(id: String) = api.get<T>("$b/$id")
    suspend inline fun <reified T> updateNote(id: String, body: Any) = api.patch<T>("$b/$id", body)
    suspend inline fun <reified T> deleteNote(id: String) = api.delete<T>("$b/$id")
}
