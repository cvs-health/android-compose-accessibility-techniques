/*
   Copyright 2023-2026 CVS Health and/or one of its affiliates

   Licensed under the Apache License, Version 2.0 (the "License");
   you may not use this file except in compliance with the License.
   You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.
 */
package com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.components

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.TargetedFlingBehavior
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerScope
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.primaryContainerColor
import androidx.compose.material3.TabRowDefaults.primaryContentColor
import androidx.compose.material3.TabRowDefaults.secondaryContainerColor
import androidx.compose.material3.TabRowDefaults.secondaryContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.theme.ComposeAccessibilityTechniquesTheme
import kotlinx.coroutines.launch

// Legacy TabRow wrapper functions

/**
 * Presents a fixed [TabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatelessFixedTabGroup hoists the selected
 * tab state handling to its caller, so it is appropriate to use when the parent composable must
 * know that the tab selection has changed.
 *
 * @param tabIndex the current selected tab index
 * @param setTabIndex callback to set the current selected tab index
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [TabRow]
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatelessFixedTabGroup(
    tabIndex: Int,
    setTabIndex: (Int) -> Unit,
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    Column {
        TabRow(
            selectedTabIndex = tabIndex,
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { setTabIndex(index) },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }
        content(tabIndex)
    }
}

@Preview(showBackground = true)
@Composable
private fun StatelessFixedTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(0) }
            StatelessFixedTabGroup(
                tabIndex = tabIndex,
                setTabIndex = setTabIndex,
                tabTitles = listOf("Tab Index 0", "Tab Index 1")
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a fixed [TabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatefulFixedTabGroup performs its own
 * selected tab state handling without informing its parent composable, so it is only applicable
 * when tab selection is a pure UI operation.
 *
 * rememberSaveable is used to hold tab selection state across configuration changes.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [TabRow]
 * @param initialTabIndex the tab index to be initially displays; defaults to the first tab (0)
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatefulFixedTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    initialTabIndex: Int = 0,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(initialTabIndex) }
    StatelessFixedTabGroup(
        tabIndex = tabIndex,
        setTabIndex = setTabIndex,
        tabTitles = tabTitles,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content)
}

@Preview(showBackground = true)
@Composable
private fun StatefulFixedTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            StatefulFixedTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1"),
                initialTabIndex = 1,
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a [ScrollableTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatelessScrollableTabGroup hoists the
 * selected tab state handling to its caller, so it is appropriate to use when the parent composable
 * must know that the tab selection has changed.
 *
 * @param tabIndex the current selected tab index
 * @param setTabIndex callback to set the current selected tab index
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [TabRow]
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatelessScrollableTabGroup(
    tabIndex: Int,
    setTabIndex: (Int) -> Unit,
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    Column {
        ScrollableTabRow(
            selectedTabIndex = tabIndex,
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { setTabIndex(index) },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }
        content(tabIndex)
    }
}

@Preview(showBackground = true)
@Composable
private fun StatelessScrollableTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(0) }
            StatelessScrollableTabGroup(
                tabIndex = tabIndex,
                setTabIndex = setTabIndex,
                tabTitles = listOf("Tab Index 0", "Tab Index 1", "Tab Index 2", "Tab Index 3")
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a [ScrollableTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatefulScrollableTabGroup performs its own
 * selected tab state handling without informing its parent composable, so it is only applicable
 * when tab selection is a pure UI operation.
 *
 * rememberSaveable is used to hold tab selection state across configuration changes.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [TabRow]
 * @param initialTabIndex the tab index to be initially displays; defaults to the first tab (0)
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatefulScrollableTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    initialTabIndex: Int = 0,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(initialTabIndex) }
    StatelessScrollableTabGroup(
        tabIndex = tabIndex,
        setTabIndex = setTabIndex,
        tabTitles = tabTitles,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content)
}

@Preview(showBackground = true)
@Composable
private fun StatefulScrollableTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            StatefulScrollableTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1", "Tab Index 2", "Tab Index 3"),
                initialTabIndex = 1,
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a fixed [TabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content within a [HorizontalPager]. FixedPagedTabGroup will manage its own
 * page state, unless a [PagerState] is provided by its caller.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [TabRow]
 * @param tabContainerColor the color used for the background of this tab row. Use
 * [Color.Transparent] to have no color.
 * @param tabContentColor the preferred color for content inside this tab row. Defaults to either
 * the matching content color for containerColor, or to the current LocalContentColor if
 * containerColor is not a color from the theme.
 * @param pagerState the state of the [HorizontalPager]. Must supply the correct count of pages.
 * @param pagerContentPadding the padding around the entire tab pane pager.
 * @param pageSize determines how pages are laid out.
 * @param beyondViewportPageCount pages before and after the selected tab pane to be composed.
 * @param pageSpacing spacing between pages.
 * @param verticalAlignment how pages are aligned vertically
 * @param flingBehavior how the tab panes react to user scroll gestures
 * @param userScrollEnabled whether the tab panes can be scrolled by user gestures (or only by the tabs)
 * @param reverseLayout reverses direction of layout and scrolling
 * @param pageKey returns a unique, stable item key for each page index value
 * @param pageNestedScrollConnection determines how nested lists act
 * @param pageContent displays the contents of a tab pane, given its page index in the context of a [PagerScope]
 */
@Composable
fun FixedPagedTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    tabContainerColor: Color = primaryContainerColor,
    tabContentColor: Color = primaryContentColor,
    pagerState: PagerState = rememberPagerState {
        tabTitles.size
    },
    pagerModifier: Modifier = Modifier,
    pagerContentPadding: PaddingValues = PaddingValues(0.dp),
    pageSize: PageSize = PageSize.Fill,
    beyondViewportPageCount: Int = 0,
    pageSpacing: Dp = 0.dp,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    flingBehavior: TargetedFlingBehavior = PagerDefaults.flingBehavior(state = pagerState),
    userScrollEnabled: Boolean = true,
    reverseLayout: Boolean = false,
    pageKey: ((index: Int) -> Any)? = null,
    pageNestedScrollConnection: NestedScrollConnection = PagerDefaults.pageNestedScrollConnection(
        pagerState,
        Orientation.Horizontal
    ),
    pageContent: @Composable PagerScope.(page: Int) -> Unit
) {
    // Key technique: HorizontalPager coordinates the TabRow selected tab using rememberPagerState
    // and its currentPage property and animateScrollToPage() method run within a coroutine scope.
    val pagerCoroutineScope = rememberCoroutineScope()
    Column {
        TabRow(
            selectedTabIndex = pagerState.currentPage,
            modifier = modifier,
            containerColor = tabContainerColor,
            contentColor = tabContentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        pagerCoroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = pagerModifier,
            contentPadding = pagerContentPadding,
            pageSize = pageSize,
            beyondViewportPageCount = beyondViewportPageCount,
            pageSpacing = pageSpacing,
            verticalAlignment = verticalAlignment,
            flingBehavior = flingBehavior,
            userScrollEnabled = userScrollEnabled,
            reverseLayout = reverseLayout,
            key = pageKey,
            pageNestedScrollConnection = pageNestedScrollConnection,
            pageContent = pageContent
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FixedPagedTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            FixedPagedTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1")
            ) { pageIndex ->
                Text( "This is tab ${pageIndex}.")
            }
        }
    }
}

// PrimaryTabRow wrapper functions

/**
 * Presents a fixed [PrimaryTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatelessFixedTabGroup hoists the selected
 * tab state handling to its caller, so it is appropriate to use when the parent composable must
 * know that the tab selection has changed.
 *
 * @param tabIndex the current selected tab index
 * @param setTabIndex callback to set the current selected tab index
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [PrimaryTabRow]
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatelessFixedPrimaryTabGroup(
    tabIndex: Int,
    setTabIndex: (Int) -> Unit,
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    Column {
        PrimaryTabRow (
            selectedTabIndex = tabIndex,
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { setTabIndex(index) },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }
        content(tabIndex)
    }
}

@Preview(showBackground = true)
@Composable
private fun StatelessFixedPrimaryTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(0) }
            StatelessFixedPrimaryTabGroup(
                tabIndex = tabIndex,
                setTabIndex = setTabIndex,
                tabTitles = listOf("Tab Index 0", "Tab Index 1")
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a fixed [PrimaryTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatefulFixedTabGroup performs its own
 * selected tab state handling without informing its parent composable, so it is only applicable
 * when tab selection is a pure UI operation.
 *
 * rememberSaveable is used to hold tab selection state across configuration changes.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [PrimaryTabRow]
 * @param initialTabIndex the tab index to be initially displays; defaults to the first tab (0)
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatefulFixedPrimaryTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    initialTabIndex: Int = 0,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(initialTabIndex) }
    StatelessFixedPrimaryTabGroup(
        tabIndex = tabIndex,
        setTabIndex = setTabIndex,
        tabTitles = tabTitles,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content)
}

@Preview(showBackground = true)
@Composable
private fun StatefulFixedPrimaryTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            StatefulFixedPrimaryTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1"),
                initialTabIndex = 1,
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a [PrimaryScrollableTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatelessScrollableTabGroup hoists the
 * selected tab state handling to its caller, so it is appropriate to use when the parent composable
 * must know that the tab selection has changed.
 *
 * @param tabIndex the current selected tab index
 * @param setTabIndex callback to set the current selected tab index
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [PrimaryScrollableTabRow]
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatelessPrimaryScrollableTabGroup(
    tabIndex: Int,
    setTabIndex: (Int) -> Unit,
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    Column {
        PrimaryScrollableTabRow(
            selectedTabIndex = tabIndex,
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { setTabIndex(index) },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }
        content(tabIndex)
    }
}

@Preview(showBackground = true)
@Composable
private fun StatelessPrimaryScrollableTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(0) }
            StatelessPrimaryScrollableTabGroup(
                tabIndex = tabIndex,
                setTabIndex = setTabIndex,
                tabTitles = listOf("Tab Index 0", "Tab Index 1", "Tab Index 2", "Tab Index 3")
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a [PrimaryScrollableTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatefulScrollableTabGroup performs its own
 * selected tab state handling without informing its parent composable, so it is only applicable
 * when tab selection is a pure UI operation.
 *
 * rememberSaveable is used to hold tab selection state across configuration changes.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [PrimaryScrollableTabRow]
 * @param initialTabIndex the tab index to be initially displays; defaults to the first tab (0)
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatefulPrimaryScrollableTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    initialTabIndex: Int = 0,
    containerColor: Color = primaryContainerColor,
    contentColor: Color = primaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(initialTabIndex) }
    StatelessPrimaryScrollableTabGroup(
        tabIndex = tabIndex,
        setTabIndex = setTabIndex,
        tabTitles = tabTitles,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content)
}

@Preview(showBackground = true)
@Composable
private fun StatefulPrimaryScrollableTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            StatefulPrimaryScrollableTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1", "Tab Index 2", "Tab Index 3"),
                initialTabIndex = 1,
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a fixed [PrimaryTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content within a [HorizontalPager]. FixedPagedTabGroup will manage its own
 * page state, unless a [PagerState] is provided by its caller.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [PrimaryTabRow]
 * @param tabContainerColor the color used for the background of this tab row. Use
 * [Color.Transparent] to have no color.
 * @param tabContentColor the preferred color for content inside this tab row. Defaults to either
 * the matching content color for containerColor, or to the current LocalContentColor if
 * containerColor is not a color from the theme.
 * @param pagerState the state of the [HorizontalPager]. Must supply the correct count of pages.
 * @param pagerContentPadding the padding around the entire tab pane pager.
 * @param pageSize determines how pages are laid out.
 * @param beyondViewportPageCount pages before and after the selected tab pane to be composed.
 * @param pageSpacing spacing between pages.
 * @param verticalAlignment how pages are aligned vertically
 * @param flingBehavior how the tab panes react to user scroll gestures
 * @param userScrollEnabled whether the tab panes can be scrolled by user gestures (or only by the tabs)
 * @param reverseLayout reverses direction of layout and scrolling
 * @param pageKey returns a unique, stable item key for each page index value
 * @param pageNestedScrollConnection determines how nested lists act
 * @param pageContent displays the contents of a tab pane, given its page index in the context of a [PagerScope]
 */
@Composable
fun FixedPagedPrimaryTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    tabContainerColor: Color = primaryContainerColor,
    tabContentColor: Color = primaryContentColor,
    pagerState: PagerState = rememberPagerState {
        tabTitles.size
    },
    pagerModifier: Modifier = Modifier,
    pagerContentPadding: PaddingValues = PaddingValues(0.dp),
    pageSize: PageSize = PageSize.Fill,
    beyondViewportPageCount: Int = 0,
    pageSpacing: Dp = 0.dp,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    flingBehavior: TargetedFlingBehavior = PagerDefaults.flingBehavior(state = pagerState),
    userScrollEnabled: Boolean = true,
    reverseLayout: Boolean = false,
    pageKey: ((index: Int) -> Any)? = null,
    pageNestedScrollConnection: NestedScrollConnection = PagerDefaults.pageNestedScrollConnection(
        pagerState,
        Orientation.Horizontal
    ),
    pageContent: @Composable PagerScope.(page: Int) -> Unit
) {
    // Key technique: HorizontalPager coordinates the PrimaryTabRow's selected tab using
    // rememberPagerState and its currentPage property and animateScrollToPage() method run within
    // a coroutine scope.
    val pagerCoroutineScope = rememberCoroutineScope()
    Column {
        PrimaryTabRow(
            selectedTabIndex = pagerState.currentPage,
            modifier = modifier,
            containerColor = tabContainerColor,
            contentColor = tabContentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        pagerCoroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = pagerModifier,
            contentPadding = pagerContentPadding,
            pageSize = pageSize,
            beyondViewportPageCount = beyondViewportPageCount,
            pageSpacing = pageSpacing,
            verticalAlignment = verticalAlignment,
            flingBehavior = flingBehavior,
            userScrollEnabled = userScrollEnabled,
            reverseLayout = reverseLayout,
            key = pageKey,
            pageNestedScrollConnection = pageNestedScrollConnection,
            pageContent = pageContent
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FixedPagedPrimaryTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            FixedPagedPrimaryTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1")
            ) { pageIndex ->
                Text( "This is tab ${pageIndex}.")
            }
        }
    }
}

// SecondaryTabRow wrapper functions


/**
 * Presents a fixed [SecondaryTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatelessFixedTabGroup hoists the selected
 * tab state handling to its caller, so it is appropriate to use when the parent composable must
 * know that the tab selection has changed.
 *
 * @param tabIndex the current selected tab index
 * @param setTabIndex callback to set the current selected tab index
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [SecondaryTabRow]
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatelessFixedSecondaryTabGroup(
    tabIndex: Int,
    setTabIndex: (Int) -> Unit,
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    containerColor: Color = secondaryContainerColor,
    contentColor: Color = secondaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    Column {
        SecondaryTabRow(
            selectedTabIndex = tabIndex,
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { setTabIndex(index) },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }
        content(tabIndex)
    }
}

@Preview(showBackground = true)
@Composable
private fun StatelessFixedSecondaryTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(0) }
            StatelessFixedSecondaryTabGroup(
                tabIndex = tabIndex,
                setTabIndex = setTabIndex,
                tabTitles = listOf("Tab Index 0", "Tab Index 1")
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a fixed [SecondaryTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatefulFixedSecondaryTabGroup performs its
 * own selected tab state handling without informing its parent composable, so it is only applicable
 * when tab selection is a pure UI operation.
 *
 * rememberSaveable is used to hold tab selection state across configuration changes.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [SecondaryTabRow]
 * @param initialTabIndex the tab index to be initially displays; defaults to the first tab (0)
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatefulFixedSecondaryTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    initialTabIndex: Int = 0,
    containerColor: Color = secondaryContainerColor,
    contentColor: Color = secondaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(initialTabIndex) }
    StatelessFixedSecondaryTabGroup(
        tabIndex = tabIndex,
        setTabIndex = setTabIndex,
        tabTitles = tabTitles,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content)
}

@Preview(showBackground = true)
@Composable
private fun StatefulFixedSecondaryTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            StatefulFixedSecondaryTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1"),
                initialTabIndex = 1,
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a [SecondaryScrollableTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatelessSecondaryScrollableTabGroup hoists
 * the selected tab state handling to its caller, so it is appropriate to use when the parent
 * composable must know that the tab selection has changed.
 *
 * @param tabIndex the current selected tab index
 * @param setTabIndex callback to set the current selected tab index
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [SecondaryScrollableTabRow]
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatelessSecondaryScrollableTabGroup(
    tabIndex: Int,
    setTabIndex: (Int) -> Unit,
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    containerColor: Color = secondaryContainerColor,
    contentColor: Color = secondaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    Column {
        SecondaryScrollableTabRow(
            selectedTabIndex = tabIndex,
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = tabIndex == index,
                    onClick = { setTabIndex(index) },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }
        content(tabIndex)
    }
}

@Preview(showBackground = true)
@Composable
private fun StatelessSecondaryScrollableTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(0) }
            StatelessSecondaryScrollableTabGroup(
                tabIndex = tabIndex,
                setTabIndex = setTabIndex,
                tabTitles = listOf("Tab Index 0", "Tab Index 1", "Tab Index 2", "Tab Index 3")
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a [SecondaryScrollableTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content when each is selected. StatefulSecondaryScrollableTabGroup
 * performs its own selected tab state handling without informing its parent composable, so it is
 * only applicable when tab selection is a pure UI operation.
 *
 * rememberSaveable is used to hold tab selection state across configuration changes.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [SecondaryScrollableTabRow]
 * @param initialTabIndex the tab index to be initially displays; defaults to the first tab (0)
 * @param containerColor the color used for the background of this tab row. Use [Color.Transparent]
 * to have no color.
 * @param contentColor the preferred color for content inside this tab row. Defaults to either the
 * matching content color for containerColor, or to the current LocalContentColor if containerColor
 * is not a color from the theme.
 * @param content displays the contents of a tab pane, given its index
 */
@Composable
fun StatefulSecondaryScrollableTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    initialTabIndex: Int = 0,
    containerColor: Color = secondaryContainerColor,
    contentColor: Color = secondaryContentColor,
    content: @Composable (tabIndex: Int) -> Unit
) {
    val (tabIndex, setTabIndex) = rememberSaveable { mutableIntStateOf(initialTabIndex) }
    StatelessSecondaryScrollableTabGroup(
        tabIndex = tabIndex,
        setTabIndex = setTabIndex,
        tabTitles = tabTitles,
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content)
}

@Preview(showBackground = true)
@Composable
private fun StatefulSecondaryScrollableTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            StatefulSecondaryScrollableTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1", "Tab Index 2", "Tab Index 3"),
                initialTabIndex = 1,
            ) { selectedTabIndex ->
                Text( "This is tab $selectedTabIndex.")
            }
        }
    }
}

/**
 * Presents a fixed [SecondaryTabRow] of [String] labels in [Tab] composables and displays their
 * corresponding tab pane content within a [HorizontalPager]. FixedPagedSecondaryTabGroup will
 * manage its own page state, unless a [PagerState] is provided by its caller.
 *
 * @param tabTitles the list of all tab titles; tabIndex must be within the range of this list
 * @param modifier optional [Modifier] of the [SecondaryTabRow]
 * @param tabContainerColor the color used for the background of this tab row. Use
 * [Color.Transparent] to have no color.
 * @param tabContentColor the preferred color for content inside this tab row. Defaults to either
 * the matching content color for containerColor, or to the current LocalContentColor if
 * containerColor is not a color from the theme.
 * @param pagerState the state of the [HorizontalPager]. Must supply the correct count of pages.
 * @param pagerContentPadding the padding around the entire tab pane pager.
 * @param pageSize determines how pages are laid out.
 * @param beyondViewportPageCount pages before and after the selected tab pane to be composed.
 * @param pageSpacing spacing between pages.
 * @param verticalAlignment how pages are aligned vertically
 * @param flingBehavior how the tab panes react to user scroll gestures
 * @param userScrollEnabled whether the tab panes can be scrolled by user gestures (or only by the tabs)
 * @param reverseLayout reverses direction of layout and scrolling
 * @param pageKey returns a unique, stable item key for each page index value
 * @param pageNestedScrollConnection determines how nested lists act
 * @param pageContent displays the contents of a tab pane, given its page index in the context of a [PagerScope]
 */
@Composable
fun FixedPagedSecondaryTabGroup(
    tabTitles: List<String>,
    modifier: Modifier = Modifier,
    tabContainerColor: Color = secondaryContainerColor,
    tabContentColor: Color = secondaryContentColor,
    pagerState: PagerState = rememberPagerState {
        tabTitles.size
    },
    pagerModifier: Modifier = Modifier,
    pagerContentPadding: PaddingValues = PaddingValues(0.dp),
    pageSize: PageSize = PageSize.Fill,
    beyondViewportPageCount: Int = 0,
    pageSpacing: Dp = 0.dp,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    flingBehavior: TargetedFlingBehavior = PagerDefaults.flingBehavior(state = pagerState),
    userScrollEnabled: Boolean = true,
    reverseLayout: Boolean = false,
    pageKey: ((index: Int) -> Any)? = null,
    pageNestedScrollConnection: NestedScrollConnection = PagerDefaults.pageNestedScrollConnection(
        pagerState,
        Orientation.Horizontal
    ),
    pageContent: @Composable PagerScope.(page: Int) -> Unit
) {
    // Key technique: HorizontalPager coordinates the SecondaryTabRow's selected tab using
    // rememberPagerState and its currentPage property and animateScrollToPage() method run within a
    // coroutine scope.
    val pagerCoroutineScope = rememberCoroutineScope()
    Column {
        SecondaryTabRow(
            selectedTabIndex = pagerState.currentPage,
            modifier = modifier,
            containerColor = tabContainerColor,
            contentColor = tabContentColor
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        pagerCoroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    modifier = Modifier.visibleFocusBorder(),
                    text = { Text(text = title) }
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = pagerModifier,
            contentPadding = pagerContentPadding,
            pageSize = pageSize,
            beyondViewportPageCount = beyondViewportPageCount,
            pageSpacing = pageSpacing,
            verticalAlignment = verticalAlignment,
            flingBehavior = flingBehavior,
            userScrollEnabled = userScrollEnabled,
            reverseLayout = reverseLayout,
            key = pageKey,
            pageNestedScrollConnection = pageNestedScrollConnection,
            pageContent = pageContent
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FixedPagedSecondaryTabGroupPreview() {
    ComposeAccessibilityTechniquesTheme {
        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
        ) {
            FixedPagedSecondaryTabGroup(
                tabTitles = listOf("Tab Index 0", "Tab Index 1")
            ) { pageIndex ->
                Text( "This is tab ${pageIndex}.")
            }
        }
    }
}
