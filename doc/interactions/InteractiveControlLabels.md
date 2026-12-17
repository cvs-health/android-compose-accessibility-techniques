# Interactive Control Labels
All interactive controls must have associated labels, as required by WCAG [Success Criterion 1.3.1 Info and Relationships](https://www.w3.org/TR/WCAG22/#info-and-relationships). Android Jetpack Compose uses several techniques to associate controls and labels, depending on the control type.

## Use the `label` parameter to associate a floating label with a `TextField`

`TextField` and `OutlinedTextField` composables that use a floating label are labeled by their `label` parameter.

For example:

```kotlin
val (text, setText) = remember { mutableStateOf("") }
OutlinedTextField(
    value = text,
    onValueChange = setText,
    modifier = Modifier.fillMaxWidth(),
    label = {
        Text(text = "TextField label")
    }
)
```

## Use the `contentDescription` parameter to associate a fixed text label with a `TextField`

`TextField` and `OutlinedTextField` composables that use a fixed text label must use their `semantics` `contentDescription` property as their accessibility label. This accessibility label must match (or at least contain) the exact text of the visible label.

For example:

```kotlin
val label = "TextField label"
val (text, setText) = remember { mutableStateOf("") }
Column {
    Text(text = label)
    OutlinedTextField(
        value = text,
        onValueChange = setText,
        modifier = Modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = label
            }
    )
}
```

## Use the `content` parameter to associate a label with a `Button` or `IconButton`

`Button` composables are labeled by their `@Composable` `content` parameter (which is often coded as a trailing lambda). 

For example:

```kotlin
Button(
    onClick = { /* TODO */ }
) {
    Text("Button label")
}
```

In the case of the `IconButton`, the label is sometimes only an icon, in which case, it must also have a non-null (and non-empty) `contentDescription`.

```kotlin
IconButton(onClick = { onCloseIconClick() }) {
    Icon(
        painter = painterResource(id = R.drawable.ic_close_outline),
        contentDescription = "Close"
    )
}
```

## Use wrapping layouts to label the `Checkbox`, `Switch`, and `RadioButton` composables

The `Checkbox`, `Switch`, and `RadioButton` composables all require a wrapping layout with special coding to associate a label with the control.

For example, a `Checkbox` can be labeled as follows.

```kotlin
val (checkboxValue, setCheckboxValue) = remember { mutablestateOf(false) }
Row(
    modifier = modifier
        .toggleable(
            value = checkboxValue,
            role = Role.Checkbox,
            onValueChange = setCheckboxValue
        ),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(
        checked = checkboxValue,
        onCheckedChange = null,
        modifier = Modifier.minimumInteractiveComponentSize()
    )
    Text(
        text = "Checkbox", 
        modifier = Modifier.padding(end = 12.dp)
    )
}
```

The key points are:

1. Set `Modifier.toggleable` on the enclosing `Row` layout with the checkbox state handling and `role = Role.Checkbox`. (Applying the click handler here automatically merges the child descendants' semantics.)
2. In the `Checkbox`, set `onCheckedChange = null`.
3. Appropriately size the `Checkbox` using `Modifier.minimumInteractiveComponentSize()` (Material 3) or `Modifier.defaultMinSize()` (Material 2), because nulling `onCheckedChange` will remove Compose's automatic tap target padding.  

`Switch` works similarly with `role = Role.Switch`.

`RadioButton` requires `Modifier.selectable` on the enclosing `Row` layout, `role = Role.RadioButton`, and the layout enclosing all of the labeling radio button layouts (here, a `Column`) requires `Modifier.selectableGroup()` to impose single-selection semantics.

For example, a `RadioButton` group can be labeled as follows.

```kotlin
val initialRadioButtonIndex = 0
val buttonLabels = listOf("Cash", "Check", "Credit card")
val (radioButtonSelection, setRadioButtonSelection) = remember { mutableState(initialRadioButtonIndex) }
Column {
    // Technique: Provide a group label. Note: This label is not associated with the RadioButton 
    // group. Therefore, each RadioButton's item label must describe its context well enough itself.
    Text(text = "Payment method")
    
    // Technique: Apply Modifier.selectableGroup() around all radio button items.
    Column(modifier = Modifier.selectableGroup()) {
        buttonLabels.forEachIndexed { index: Int, label: String ->
            // Technique: Group each RadioButton item in a selectable Row.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    // Technique: Apply Modifier.selectable() and role=Role.RadioButton to each 
                    // radio button item row. This groups the Row's RadioButton and Text label 
                    // together.
                    .selectable(
                        selected = (radioButtonSelectionState == index),
                        role = Role.RadioButton,
                        onClick = setRadioButtonSelection
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (radioButtonSelectionState == index),
                    // Technique: Do not provide an onClick to each RadioButton; let the Row do it.
                    onClick = null, 
                    // Technique: Make the RadioButton as large as it would be if it had a non-null 
                    // onClick.
                    modifier = Modifier.minimumInteractiveComponentSize()
                )
                // Technique: Label each RadioButton
                Text(
                    text = label,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }
    }
}
```

Note that Jetpack Compose cannot associate group labels with grouped controls like `RadioButton` groups. Each such grouped control's label must provide sufficient group context to be meaningful when announced by a screen reader program. If necessary, additional context can be provided using `Modifier.semantics` `contentDescription` on each `RadioButton` item label.

## Use a visible label text and the `Modifier.semantics` `contentDescription` property to associate a label with a `Slider` or `RangeSlider`

`Slider` and `RangeSlider` composables are labeled by their `contentDescription` semantics property. They must also have a visible label and the text of the visible label must be present in the `contentDescription`.

Notes: 

- `Slider` composables also require keyboard accessibility remediation, `stateDescription`, and `liveRegion` semantics, but these are not shown below.
- `RangeSlider` composable are not keyboard accessible, so should be avoided in Compose screens, if possible. 
    - (Even wrapping a View-based `RangeSlider` in `AndroidView` will fail due to a known keyboard focus issue with View interop. See https://issuetracker.google.com/issues/255628260 for details.)

For example:

```kotlin

// Technique: Provide a visible label
val labelText = "Rating"
Text(labelText)

val (ratingValue, setRatingValue) = remember { mutableStateOf(0.0f) }
val range = 0f..10f
val steps = 9 // steps between the start and end point (exclusive of both)
Slider(
    state = rememberSliderState(
        value = ratingValue,
        steps = steps,
        trackRange = range
    ),
    onValueChange = setRatingValue,
    modifier = Modifier
        // ... handle keyboard accessibility
        .semantics {
            // Technique: Slider contentDescription must duplicate label text, because Slider does 
            // not support a text label. (See https://issuetracker.google.com/issues/236988201.)
            // However, contentDescription can extend the label text.
            contentDescription = labelText
            // ... handle stateDescription and liveRegion announcement
        },
)
```

(Note: The hard-coded text shown in these examples is only used for simplicity. _Always_ use externalized string resource references in actual code.)

----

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
