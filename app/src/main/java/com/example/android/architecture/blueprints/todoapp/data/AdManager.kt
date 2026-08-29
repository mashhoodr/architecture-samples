/*
 * Copyright 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.android.architecture.blueprints.todoapp.data

import android.content.Context
import com.google.android.libraries.ads.mobile.sdk.MobileAds
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Interface to manage Google Mobile Ads SDK.
 */
interface AdManager {
    suspend fun initialize()
}

/**
 * Implementation of [AdManager].
 */
@Singleton
class AdManagerImpl @Inject constructor(
    private val context: Context,
    private val ioDispatcher: CoroutineDispatcher
) : AdManager {

    override suspend fun initialize() {
        withContext(ioDispatcher) {
            try {
                Timber.d("Initializing GMA Next-Gen SDK...")
                // AdMob sample App ID
                val config = InitializationConfig.Builder("ca-app-pub-3940256099942544~3347511713")
                    .build()
                
                MobileAds.initialize(context, config)
                Timber.d("GMA Next-Gen SDK Initialized.")
            } catch (e: Exception) {
                Timber.e(e, "Failed to initialize GMA Next-Gen SDK")
            }
        }
    }
}
