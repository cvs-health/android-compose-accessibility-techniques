# Keyboard Types and Options
It is generally necessary to explicitly set the soft keyboard type (and other options) of text input controls in order to obtain the appropriate values for data, create a good user experience, and to support part of the WCAG [Success Criterion 1.3.5 Identify Input Purpose](https://www.w3.org/TR/WCAG22/#identify-input-purpose).

The soft keyboard type and options are set by the `keyboardOptions` property of any `TextField` composable. The complete list of keyboard options includes `capitalization`, `autoCorrectEnabled`, and `keyboardType`, as described in this Android documentation: [KeyboardOptions](https://developer.android.com/reference/kotlin/androidx/compose/foundation/text/KeyboardOptions). The list of `keyboardType` values is available here:
[KeyboardType](https://developer.android.com/reference/kotlin/androidx/compose/ui/text/input/KeyboardType). (The `imeActions` keyboard option is described separately, in conjunction with `TextField` `keyboardActions` property.)

In the following example, a text input field accepts a phone number using the dial keypad style of soft keyboard using `keyboardType = KeyboardType.Phone`.

```kotlin
OutlinedTextField(
    // ...
    label = {
        Text("Phone")
    },
    keyboardOptions = KeyboardOptions.Default.copy(
        keyboardType = KeyboardType.Phone
    )
)
```

The `keyboardOptions` property can either be set by copying the `KeyboardOptions.Default` object (with adjusted properties) or by creating a new object using the `KeyboardOptions()` constructor.

## Special Case: Passwords
Password fields need two forms of special keyboard handling:

1. Set the keyboard type to `KeyboardType.Password` or `KeyboardType.NumberPassword` when the password is hidden and `KeyboardType.PasswordVisible` when the password is visible.
2. Set the keyboard option `autoCorrectEnabled = false`.

However, setting `KeyboardType.Password` or `KeyboardType.NumberPassword` does not supply input field masking; they only control the soft keyboard. Instead, use `SecureTextField` (or one of its variants) for input field masking.

(In Compose applications before Compose version 1.13.0 (and Material Design 3, version 1.5.0), add `visualTransformation = PasswordVisualTransformation()` to a `TextField` for masking.)

For example:

```kotlin
OutlinedSecureTextField(
    // ...
    label = {
        Text("Password")
    },
    keyboardOptions = KeyboardOptions.Default.copy(
        autoCorrectEnabled = false,
        keyboardType = KeyboardType.Password
    )
)
```

Notes:

* For some devices and configurations, different keyboard types will display the same soft keyboard.
* Adding `android:windowSoftInputMode="adjustResize"` to the `<activity>` element in AndroidManifest.xml can help fit both screen content and the soft keyboard on-screen at the same time. When `edgeToEdge()` is in play, it is also necessary to apply `Modifier.consumeWindowInsets(contentPadding)` and `Modifier.imePadding()` (or alternatives) in the outermost layout within the page `Scaffold` for the adjustment to take effect. Do this before applying a scrolling modifier to the layout.
* The other part of supporting WCAG [Success Criterion 1.3.5 Identify Input Purpose](https://www.w3.org/TR/WCAG22/#identify-input-purpose) involves using [Autofill Controls](../components/AutofillControls.md) techniques where possible.
    * In the case of password fields, this involves setting `Modifier.semantics` `contentType` to `ContentType.NewPassword` or `ContentType.Password`.
* It is also necessary to handle the keyboard trap in stock `TextField` composables to avoid issues with WCAG [Success Criterion 2.1.2 No Keyboard Trap](https://www.w3.org/TR/WCAG22/#no-keyboard-trap).
* The hard-coded text shown in these examples is only used for simplicity. _Always_ use externalized string resource references in actual code.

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