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
public val flight_land: ImageVector
    get() {
        if (_flight_land != null) {
            return _flight_land!!
        }
        _flight_land =
            ImageVector.Builder(
                name = "flight_land",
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
                        moveTo(3f, 21f)
                        verticalLineTo(19f)
                        horizontalLineTo(21f)
                        verticalLineToRelative(2f)
                        horizontalLineTo(3f)
                        close()
                        moveTo(18.55f, 15.95f)
                        lineTo(3f, 11.52f)
                        verticalLineTo(4.25f)
                        lineTo(5.4f, 4.93f)
                        lineTo(6.6f, 8.4f)
                        lineToRelative(3.45f, 0.98f)
                        lineTo(9.18f, 0.8f)
                        lineToRelative(2.88f, 0.85f)
                        lineToRelative(3.2f, 9.23f)
                        lineToRelative(4.3f, 1.22f)
                        quadToRelative(0.63f, 0.2f, 1.04f, 0.72f)
                        reflectiveQuadTo(21f, 14.02f)
                        quadToRelative(0f, 0.88f, -0.71f, 1.54f)
                        reflectiveQuadToRelative(-1.74f, 0.39f)
                        close()
                    }
                }
                .build()
        return _flight_land!!
    }

private var _flight_land: ImageVector? = null