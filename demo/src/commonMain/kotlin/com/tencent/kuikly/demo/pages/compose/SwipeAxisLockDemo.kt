/*
 * Tencent is pleased to support the open source community by making KuiklyUI
 * available.
 * Copyright (C) 2026 Tencent. All rights reserved.
 * Licensed under the License of KuiklyUI;
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * https://github.com/Tencent-TDS/KuiklyUI/blob/main/LICENSE
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:OptIn(ExperimentalFoundationApi::class)

package com.tencent.kuikly.demo.pages.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.tencent.kuikly.compose.ComposeContainer
import com.tencent.kuikly.compose.animation.core.FloatExponentialDecaySpec
import com.tencent.kuikly.compose.animation.core.generateDecayAnimationSpec
import com.tencent.kuikly.compose.animation.core.tween
import com.tencent.kuikly.compose.foundation.ExperimentalFoundationApi
import com.tencent.kuikly.compose.foundation.background
import com.tencent.kuikly.compose.foundation.gestures.AnchoredDraggableState
import com.tencent.kuikly.compose.foundation.gestures.DraggableAnchors
import com.tencent.kuikly.compose.foundation.gestures.Orientation
import com.tencent.kuikly.compose.foundation.gestures.anchoredDraggable
import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.fillMaxSize
import com.tencent.kuikly.compose.foundation.layout.fillMaxWidth
import com.tencent.kuikly.compose.foundation.layout.height
import com.tencent.kuikly.compose.foundation.layout.offset
import com.tencent.kuikly.compose.foundation.layout.padding
import com.tencent.kuikly.compose.foundation.lazy.LazyColumn
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.setContent
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.unit.IntOffset
import com.tencent.kuikly.compose.ui.unit.dp
import com.tencent.kuikly.compose.ui.unit.sp
import com.tencent.kuikly.core.annotations.Page
import kotlin.math.roundToInt

@Page("SwipeAxisLockDemo")
class SwipeAxisLockDemo : ComposeContainer() {

    override fun willInit() {
        super.willInit()
        setContent {
            ComposeNavigationBar("Drag axis lock demo") {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().background(Color(0xFFF5F5F5)),
                ) {
                    item {
                        Text(
                            "Scroll mostly vertically while adding horizontal drift (for example, " +
                                "horizontal displacement up to about 0.9x the vertical displacement). " +
                                "A row should stay put; only a gesture whose horizontal movement " +
                                "dominates should move it and reveal the action area.",
                            modifier = Modifier.padding(16.dp),
                            color = Color(0xFF333333),
                            fontSize = 14.sp,
                        )
                    }
                    items(80) { index ->
                        SwipeRow(index)
                    }
                }
            }
        }
    }
}

@Composable
private fun SwipeRow(index: Int) {
    val state = remember {
        AnchoredDraggableState(
            initialValue = 0,
            anchors = DraggableAnchors {
                0 at 0f
                1 at -300f
            },
            positionalThreshold = { distance -> distance * 0.3f },
            velocityThreshold = { 1000f },
            snapAnimationSpec = tween(200),
            decayAnimationSpec = FloatExponentialDecaySpec().generateDecayAnimationSpec(),
        )
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .anchoredDraggable(
                state = state,
                orientation = Orientation.Horizontal,
            ),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Color(0xFFEF5350)),
            contentAlignment = Alignment.CenterEnd,
        ) {
            Text(
                "Action",
                color = Color.White,
                modifier = Modifier.padding(end = 24.dp),
            )
        }
        val offsetX = if (state.offset.isNaN()) 0f else state.offset
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .offset { IntOffset(offsetX.roundToInt(), 0) }
                .background(Color.White)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                "Row $index",
                color = Color(0xFF333333),
            )
        }
    }
}
