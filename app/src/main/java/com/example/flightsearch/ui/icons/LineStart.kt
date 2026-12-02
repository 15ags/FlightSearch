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
public val line_start: ImageVector
    get() {
        if (_line_start != null) {
            return _line_start!!
        }
        _line_start =
            ImageVector.Builder(
                name = "line_start",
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
                        moveTo(4.5f, 14.5f)
                        quadToRelative(-1.05f, 0f, -1.78f, -0.73f)
                        reflectiveQuadTo(2f, 12f)
                        reflectiveQuadTo(2.73f, 10.23f)
                        reflectiveQuadTo(4.5f, 9.5f)
                        quadToRelative(0.78f, 0f, 1.4f, 0.42f)
                        reflectiveQuadTo(6.8f, 11f)
                        horizontalLineTo(22f)
                        verticalLineToRelative(2f)
                        horizontalLineTo(6.8f)
                        quadTo(6.53f, 13.65f, 5.9f, 14.08f)
                        reflectiveQuadTo(4.5f, 14.5f)
                        close()
                    }
                }
                .build()
        return _line_start!!
    }

private var _line_start: ImageVector? = null
