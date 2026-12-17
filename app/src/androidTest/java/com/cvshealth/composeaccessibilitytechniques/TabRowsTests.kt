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
package com.cvshealth.composeaccessibilitytechniques

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertAll
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasAnyDescendant
import androidx.compose.ui.test.hasNoScrollAction
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasTextExactly
import androidx.compose.ui.test.isHeading
import androidx.compose.ui.test.isNotSelected
import androidx.compose.ui.test.isSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToIndex
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.components.genericScaffoldTitleTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.TabRowsScreen
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample1HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample1TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample1TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample2HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample2TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample2TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample3HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample3TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample3TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample4HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample4PagerTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample4TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample4TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample5HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample5TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample5TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample6HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample6TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample6TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample7HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample7TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample7TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample8HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample8PagerTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample8TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample8TabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample9HeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample9PrimaryTabRowTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample9SecondaryTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsExample9TabContentTestTagBase
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsHeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsNestedTabRowExamplesHeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsPrimaryTabRowExamplesHeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.tab_rows.tabRowsSecondaryTabRowExamplesHeadingTestTag
import com.cvshealth.accessibility.apps.composeaccessibilitytechniques.ui.theme.ComposeAccessibilityTechniquesTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TabRowsTests {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Before
    fun setup() {
        composeTestRule.setContent {
            ComposeAccessibilityTechniquesTheme {
                TabRowsScreen { }
            }
        }
    }

    @Test
    fun verifyScreenHasPaneTitle() {
        composeTestRule.onNode(hasPaneTitle()).assertExists()
    }

    @Test
    fun verifyHeadingsCount() {
        composeTestRule.onAllNodes(isHeading()).assertCountEquals(14)
    }

    @Test
    fun verifyHeadingsAreHeadings() {
        composeTestRule
            .onNode(hasTestTag(genericScaffoldTitleTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsHeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsPrimaryTabRowExamplesHeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample1HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample2HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample3HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample4HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsSecondaryTabRowExamplesHeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample5HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample6HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample7HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample8HeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsNestedTabRowExamplesHeadingTestTag) and isHeading())
            .assertExists()
        composeTestRule
            .onNode(hasTestTag(tabRowsExample9HeadingTestTag) and isHeading())
            .assertExists()
    }

    @Test
    fun verifyExampleListItemsAreNotHeadings() {
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample1TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample2TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample3TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample4TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample5TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample6TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample7TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample8TabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
        composeTestRule
            .onNode(
                hasTestTag(tabRowsExample9PrimaryTabRowTestTag)
                        and
                        !isHeading()
                        and
                        !hasAnyDescendant(isHeading())
            )
            .assertExists()
    }

    @Test
    fun verifyEveryHeadingsHasATestTag() {
        composeTestRule.onNode(hasNoTestTag() and isHeading()).assertDoesNotExist()
    }

    @Test
    fun verifyFixedTabs1InitialState() {
        // find tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample1TabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample1TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)
        tabs.assertAll(hasRole(Role.Tab))

        // verify all tabs are displayed
        (0..4).forEach { tabIndex ->
            tabs[tabIndex].assertIsDisplayed()
        }

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample1TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs1ExpectedBehavior() {
        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample1TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample1TabContentTestTagBase}0")
            .assertExists()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample1TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample1TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample1TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs2InitialState() {
        // find tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample2TabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample2TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)
        tabs.assertAll(hasRole(Role.Tab))

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample2TabContentTestTagBase}0").performScrollTo()

        // verify all tabs are displayed
        (0..4).forEach { tabIndex ->
            tabs[tabIndex].assertIsDisplayed()
        }

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample2TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs2ExpectedBehavior() {
        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample2TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample2TabContentTestTagBase}0")
            .assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample2TabContentTestTagBase}0").performScrollTo()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample2TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample2TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample2TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyPrimaryScrollingTabsInitialState() {
        // find tab row and verify it is horizontally scrollable
        // Note: Scrollability is on a descendant node of the tab row proper; this is an
        // implementation detail of ScrollableTabRow.
        composeTestRule.onNode(
            (hasTestTag(tabRowsExample3TabRowTestTag) or hasAnyAncestor(hasTestTag(tabRowsExample3TabRowTestTag))) and hasScrollAction()
        ).assertExists()

        // find tabs in scrollable tab row
        val tabs = composeTestRule.onAllNodes(
            hasAnyAncestor(hasTestTag(tabRowsExample3TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample3TabContentTestTagBase}0").performScrollTo()

        // verify that not all tabs are displayed
        tabs[0].performScrollTo()
        tabs[0].assertIsDisplayed()
        // Note: This test will fail if run in Landscape mode or on a tablet with enough room to
        // display the entire ScrollableTabRow.
        tabs[4].assertIsNotDisplayed()

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample2TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyPrimaryScrollingTabsExpectedBehavior() {
        // find tabs in scrollable tab row
        val tabs = composeTestRule.onAllNodes(
            hasAnyAncestor(hasTestTag(tabRowsExample3TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample3TabContentTestTagBase}0")
            .assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample3TabContentTestTagBase}0").performScrollTo()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample3TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample3TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample3TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyPagedPrimaryTabsInitialState() {
        // find tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample4TabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag(tabRowsExample4TabRowTestTag).performScrollTo()

        // find tabs in fixed paged tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample4TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)
        tabs.assertAll(hasRole(Role.Tab))

        // verify first and last tabs are displayed
        tabs[0].assertIsDisplayed()
        tabs[4].assertIsDisplayed()

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // find content pager and verify it is horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample4PagerTestTag) and hasScrollAction() and hasScrollToIndexAction()
        ).assertExists()

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyPagedPrimaryTabsExpectedBehavior() {
        // scroll past PrimaryTabRow examples
        composeTestRule.onNodeWithTag(tabRowsSecondaryTabRowExamplesHeadingTestTag).performScrollTo()

        // find tabs in fixed paged tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample4TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}0")
            .assertExists()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}0")
            .assertExists()

        // find content pager and verify it has 5 pages
        composeTestRule.onNode(
            hasTestTag(tabRowsExample4PagerTestTag)
        ).performScrollTo()

        // scroll content pager forward
        composeTestRule.onNode(
            hasTestTag(tabRowsExample4PagerTestTag)
        ).performScrollToIndex(1)

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}1")
            .assertExists()

        // scroll content pager backwards
        composeTestRule.onNode(
            hasTestTag(tabRowsExample4PagerTestTag)
        ).performScrollToIndex(0)

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample4TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs5InitialState() {
        // find tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample5TabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag(tabRowsExample5TabRowTestTag).performScrollTo()

        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample5TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)
        tabs.assertAll(hasRole(Role.Tab))

        // verify all tabs are displayed
        (0..4).forEach { tabIndex ->
            tabs[tabIndex].assertIsDisplayed()
        }

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample5TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs5ExpectedBehavior() {
        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample5TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample5TabContentTestTagBase}0")
            .assertExists()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample5TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample5TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample5TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs6InitialState() {
        // find tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample6TabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample6TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)
        tabs.assertAll(hasRole(Role.Tab))

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample6TabContentTestTagBase}0").performScrollTo()

        // verify all tabs are displayed
        (0..4).forEach { tabIndex ->
            tabs[tabIndex].assertIsDisplayed()
        }

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample6TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyFixedTabs6ExpectedBehavior() {
        // find tabs in fixed tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample6TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample6TabContentTestTagBase}0")
            .assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample6TabContentTestTagBase}0").performScrollTo()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample6TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample6TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample6TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifySecondaryScrollingTabsInitialState() {
        // find tab row and verify it is horizontally scrollable
        // Note: Scrollability is on a descendant node of the tab row proper; this is an
        // implementation detail of ScrollableTabRow.
        composeTestRule.onNode(
            (hasTestTag(tabRowsExample7TabRowTestTag) or hasAnyAncestor(hasTestTag(tabRowsExample7TabRowTestTag))) and hasScrollAction()
        ).assertExists()

        // find tabs in scrollable tab row
        val tabs = composeTestRule.onAllNodes(
            hasAnyAncestor(hasTestTag(tabRowsExample7TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample7TabContentTestTagBase}0").performScrollTo()

        // verify that not all tabs are displayed
        tabs[0].performScrollTo()
        tabs[0].assertIsDisplayed()
        // Note: This test will fail if run in Landscape mode or on a tablet with enough room to
        // display the entire ScrollableTabRow.
        tabs[4].assertIsNotDisplayed()

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample7TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifySecondaryScrollingTabsExpectedBehavior() {
        // find tabs in scrollable tab row
        val tabs = composeTestRule.onAllNodes(
            hasAnyAncestor(hasTestTag(tabRowsExample7TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample7TabContentTestTagBase}0")
            .assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample7TabContentTestTagBase}0").performScrollTo()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample7TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample7TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample7TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyPagedSecondaryTabsInitialState() {
        // find tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample8TabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag(tabRowsExample8TabRowTestTag).performScrollTo()

        // find tabs in fixed paged tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample8TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 5 tabs
        tabs.assertCountEquals(5)
        tabs.assertAll(hasRole(Role.Tab))

        // verify first and last tabs are displayed
        tabs[0].assertIsDisplayed()
        tabs[4].assertIsDisplayed()

        // verify 1st tab selected and no other tab is selected
        tabs[0].assert(isSelected())
        (1..4).forEach { tabIndex ->
            tabs[tabIndex].assert(isNotSelected())
        }

        // find content pager and verify it is horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample8PagerTestTag) and hasScrollAction() and hasScrollToIndexAction()
        ).assertExists()

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyPagedSecondaryTabsExpectedBehavior() {
        // scroll past SecondaryTabRow examples
        composeTestRule.onNodeWithTag(tabRowsNestedTabRowExamplesHeadingTestTag).performScrollTo()

        // find tabs in fixed paged tab row
        val tabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample8TabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st tab selected and 2nd tab is not selected
        tabs[0].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}0")
            .assertExists()

        // press 2nd tab
        tabs[1].performScrollTo()
        tabs[1].performClick()

        // verify 2nd tab selected and 1st tab is not selected
        tabs[1].assert(isSelected())
        tabs[0].assert(isNotSelected())

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}1")
            .assertExists()

        // verify 5th tab not selected
        tabs[4].assert(isNotSelected())

        // press 5th tab
        tabs[4].performScrollTo()
        tabs[4].performClick()

        // verify 5th tab selected and 2nd tab is not selected
        tabs[4].assert(isSelected())
        tabs[1].assert(isNotSelected())

        // verify 5th tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}4")
            .assertExists()

        // press 1st tab
        tabs[0].performScrollTo()
        tabs[0].performClick()

        // verify 1st tab selected and 5th tab is not selected
        tabs[0].assert(isSelected())
        tabs[4].assert(isNotSelected())

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}0")
            .assertExists()

        // find content pager and verify it has 5 pages
        composeTestRule.onNode(
            hasTestTag(tabRowsExample4PagerTestTag)
        ).performScrollTo()

        // scroll content pager forward
        composeTestRule.onNode(
            hasTestTag(tabRowsExample8PagerTestTag)
        ).performScrollToIndex(1)

        // verify 2nd tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}1")
            .assertExists()

        // scroll content pager backwards
        composeTestRule.onNode(
            hasTestTag(tabRowsExample8PagerTestTag)
        ).performScrollToIndex(0)

        // verify 1st tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample8TabContentTestTagBase}0")
            .assertExists()
    }

    @Test
    fun verifyNestedTabs9InitialState() {
        // find primary tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample9PrimaryTabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // find tabs in primary tab row
        val primaryTabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample9PrimaryTabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 3 primary tabs with first selected
        primaryTabs.assertCountEquals(3)
        primaryTabs.assertAll(hasRole(Role.Tab))
        primaryTabs[0].assert(isSelected())
        primaryTabs[1].assert(isNotSelected())
        primaryTabs[2].assert(isNotSelected())

        // find primary tab row and verify it is not horizontally scrollable
        composeTestRule.onNode(
            hasTestTag(tabRowsExample9PrimaryTabRowTestTag) and hasNoScrollAction()
        ).assertExists()

        // find tabs in initial secondary tab row
        val secondaryTabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag("${tabRowsExample9SecondaryTestTagBase}_0")) and hasRole(Role.Tab)
        )

        // verify 2 secondary tabs
        secondaryTabs.assertCountEquals(2)
        secondaryTabs.assertAll(hasRole(Role.Tab))

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_0").performScrollTo()

        // verify all primary tabs are displayed
        (0..2).forEach { tabIndex ->
            primaryTabs[tabIndex].assertIsDisplayed()
        }

        // verify 1st primary tab selected and no other tab is selected
        primaryTabs[0].assert(isSelected())
        (1..2).forEach { tabIndex ->
            primaryTabs[tabIndex].assert(isNotSelected())
        }

        // verify all secondary tabs are displayed
        (0..1).forEach { tabIndex ->
            secondaryTabs[tabIndex].assertIsDisplayed()
        }

        // verify 1st secondary tab selected and no other tab is selected
        secondaryTabs[0].assert(isSelected())
        secondaryTabs[1].assert(isNotSelected())

        // verify secondary tab labels
        secondaryTabs[0].assert(hasTextExactly("Tab 1.1"))
        secondaryTabs[1].assert(hasTextExactly("Tab 1.2"))

        // verify expected tab content shown
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_0")
            .assertExists()
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_0")
            .assert(hasTextExactly("Tab 1.1 Content"))
    }

    @Test
    fun verifyNestedTabs9ExpectedBehavior() {
        // find tabs in primary tab row
        val primaryTabs = composeTestRule.onAllNodes(
            hasParent(hasTestTag(tabRowsExample9PrimaryTabRowTestTag)) and hasRole(Role.Tab)
        )

        // verify 1st primary tab selected and 2nd primary tab is not selected
        primaryTabs[0].assert(isSelected())
        primaryTabs[1].assert(isNotSelected())

        // verify 1st primary tab with 1st secondary tab content exists
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_0")
            .assertExists()

        // scroll to content
        composeTestRule.onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_0").performScrollTo()

        // verify 1st primary tab with 1st secondary tab content is correct
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_0")
            .assert(hasTextExactly("Tab 1.1 Content"))

        // press 2nd primary tab
        primaryTabs[1].performScrollTo()
        primaryTabs[1].performClick()

        // verify 2nd primary tab selected and 1st primary tab is not selected
        primaryTabs[1].assert(isSelected())
        primaryTabs[0].assert(isNotSelected())

        // verify 2nd primary tab with 1st secondary tab content exists and is correct
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_1_0")
            .assertExists()
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_1_0")
            .assert(hasTextExactly("Tab 2.1 Content"))

        // find secondary tabs for 2nd primary tab
        val secondaryTabs2 = composeTestRule.onAllNodes(
            hasParent(hasTestTag("${tabRowsExample9SecondaryTestTagBase}_1")) and hasRole(Role.Tab)
        )

        // verify 1st secondary tab selected and 2nd secondary tab is not selected
        secondaryTabs2[0].assert(isSelected())
        secondaryTabs2[1].assert(isNotSelected())

        // press 2nd secondary tab
        secondaryTabs2[1].performScrollTo()
        secondaryTabs2[1].performClick()

        // verify 2nd secondary tab selected and 1st secondary tab is not selected
        secondaryTabs2[1].assert(isSelected())
        secondaryTabs2[0].assert(isNotSelected())

        // verify 2nd primary tab with 2nd secondary tab content exists and is correct
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_1_1")
            .assertExists()
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_1_1")
            .assert(hasTextExactly("Tab 2.2 Content"))

        // press 1st primary tab
        primaryTabs[0].performClick()

        // verify 2nd primary tab selected and 1st primary tab is not selected
        primaryTabs[0].assert(isSelected())
        primaryTabs[1].assert(isNotSelected())

        // verify 1st primary tab with 2nd secondary tab content exists and is correct
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_1")
            .assertExists()
        composeTestRule
            .onNodeWithTag("${tabRowsExample9TabContentTestTagBase}_0_1")
            .assert(hasTextExactly("Tab 1.2 Content"))
    }
}
