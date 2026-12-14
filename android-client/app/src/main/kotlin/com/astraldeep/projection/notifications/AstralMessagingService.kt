package com.astraldeep.projection.notifications

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * Service to handle incoming content-free wake signals.
 * This service does NOT process PHI or mesh data directly.
 */
class AstralMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        // Spec 105: Content-free wake. 
        // We ignore the payload body and trigger a mesh sync.
        
        if (remoteMessage.data.containsKey("wake")) {
            triggerMeshSync()
        }
    }

    override fun onNewToken(token: String) {
        // Handle token rotation - send to authorized node edge
    }

    private fun triggerMeshSync() {
        // This would call the Rust AstralKernel via JNI or a WorkManager task
        // to perform a signed personal-mesh log sync.
    }
}
