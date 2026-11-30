package com.scrolless.app.accessibility

import com.scrolless.app.R
import com.scrolless.app.core.model.BlockableApp
import com.scrolless.app.core.model.DetectionMethod

internal class TikTokScreenDetector(override val app: BlockableApp) : ContentCoverDetector {
    private val playerViewId = (app.getDetectionMethod() as DetectionMethod.ViewId).viewId
    override val viewIds = setOf(playerViewId)
    override val titleRes = R.string.tiktok_blocked_title
    override val descriptionRes = R.string.tiktok_blocked_description
    override fun coverBounds(nodes: List<ContentCoverNode>, activeCoverBounds: ContentBounds?): ContentBounds? = nodes.firstOrNull {
        it.viewId == playerViewId && it.bounds.isVisible && (it.isVisible || it.bounds == activeCoverBounds)
    }?.bounds
}
