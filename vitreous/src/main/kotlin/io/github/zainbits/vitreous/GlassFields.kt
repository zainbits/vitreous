package io.github.zainbits.vitreous

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.zainbits.cohesion.GlassBackdrop
import io.github.zainbits.cohesion.GlassMode
import io.github.zainbits.cohesion.GlassStyle
import io.github.zainbits.cohesion.LocalGlassMode
import io.github.zainbits.cohesion.LocalGlassStyle

/**
 * A text field on glass, such as a search bar pinned under the status bar. The glass is not elastic, so the
 * finger can place the cursor and select text; inside a [GlassGroup] it is one of the group's pieces and merges
 * with a neighbouring [GlassIconButton] like liquid. Text and icons keep the theme's [LocalContentColor].
 *
 * @param placeholder shown while [value] is empty, at reduced opacity.
 * @param leadingIcon before the text (a search icon).
 * @param trailingIcon after the text (a clear or microphone button).
 * @param height the field's minimum height; it grows with multi-line text.
 */
@Composable
public fun GlassTextField(
    value: String,
    onValueChange: (String) -> Unit,
    backdrop: GlassBackdrop?,
    modifier: Modifier = Modifier,
    placeholder: (@Composable () -> Unit)? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    textStyle: TextStyle = LocalTextStyle.current,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    shape: GlassShape = GlassShape.Capsule,
    height: Dp = 48.dp,
    style: GlassStyle = LocalGlassStyle.current,
    mode: GlassMode = LocalGlassMode.current,
    interactionSource: MutableInteractionSource? = null,
) {
    val color = LocalContentColor.current
    GlassSurface(
        backdrop = backdrop,
        modifier = modifier.heightIn(min = height),
        shape = shape,
        style = style,
        mode = mode,
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = if (leadingIcon != null) 12.dp else 18.dp, end = if (trailingIcon != null) 6.dp else 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            leadingIcon?.invoke()
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (value.isEmpty() && placeholder != null) {
                    Box(Modifier.alpha(0.62f)) {
                        CompositionLocalProvider(LocalTextStyle provides textStyle) { placeholder() }
                    }
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = enabled,
                    readOnly = readOnly,
                    singleLine = singleLine,
                    textStyle = textStyle.merge(TextStyle(color = color)),
                    keyboardOptions = keyboardOptions,
                    keyboardActions = keyboardActions,
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    interactionSource = interactionSource,
                )
            }
            trailingIcon?.invoke()
        }
    }
}

/**
 * A floating glass bar for actions over content: a cart summary with a button, a quantity stepper with
 * "Add to cart". Content is laid out in a row, centred vertically. Not elastic, so buttons inside take taps
 * normally; put it near the bottom edge above the navigation bar inset.
 */
@Composable
public fun GlassBar(
    backdrop: GlassBackdrop?,
    modifier: Modifier = Modifier,
    shape: GlassShape = GlassShape.rounded(24.dp),
    style: GlassStyle = LocalGlassStyle.current,
    mode: GlassMode = LocalGlassMode.current,
    contentPadding: PaddingValues = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable RowScope.() -> Unit,
) {
    GlassSurface(
        backdrop = backdrop,
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        style = style,
        mode = mode,
        contentAlignment = Alignment.CenterStart,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 44.dp).padding(contentPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            content = content,
        )
    }
}
