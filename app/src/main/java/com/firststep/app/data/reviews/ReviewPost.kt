package com.firststep.app.data.reviews

import com.google.firebase.Timestamp
import com.google.firebase.firestore.IgnoreExtraProperties

@IgnoreExtraProperties
data class ReviewPost(
    var id: String = "",
    var contentText: String = "",
    var reviewRequest: String = "",
    var imageUrl: String? = null,
    var authorUid: String = "",
    var createdAt: Timestamp? = null,
    var upvotes: Int = 0,
    var roastCount: Int = 0,
    var helpful: Boolean = false
)

@IgnoreExtraProperties
data class Roast(
    var message: String = "",
    var isVeteran: Boolean = false,
    var createdAt: Timestamp? = null
)
