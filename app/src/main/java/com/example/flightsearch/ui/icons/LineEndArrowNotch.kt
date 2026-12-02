package com.example.flightsearch.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val line_end_arrow_notch: ImageVector
    get() {
        if (_line_end_arrow_notch != null) {
            return _line_end_arrow_notch!!
        }
        _line_end_arrow_notch =
            ImageVector.Builder(
                name = "line_end_arrow_notch",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(11f, 19f)
                        lineToRelative(3.43f, -6f)
                        horizontalLineTo(2f)
                        verticalLineTo(11f)
                        horizontalLineTo(14.43f)
                        lineTo(11f, 5f)
                        lineToRelative(11f, 7f)
                        lineTo(11f, 19f)
                        close()
                    }
                }
                .build()
        return _line_end_arrow_notch!!
    }

private var _line_end_arrow_notch: ImageVector? = null
