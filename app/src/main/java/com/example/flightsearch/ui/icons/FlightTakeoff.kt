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
public val flight_takeoff: ImageVector
    get() {
        if (_flight_takeoff != null) {
            return _flight_takeoff!!
        }
        _flight_takeoff =
            ImageVector.Builder(
                name = "flight_takeoff",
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
                        moveTo(4.75f, 16f)
                        lineTo(1f, 9.75f)
                        lineTo(3.4f, 9.1f)
                        lineToRelative(2.8f, 2.35f)
                        lineTo(9.7f, 10.52f)
                        lineTo(4.53f, 3.63f)
                        lineTo(7.43f, 2.85f)
                        lineTo(14.9f, 9.13f)
                        lineTo(19.15f, 7.97f)
                        quadToRelative(0.8f, -0.22f, 1.51f, 0.19f)
                        reflectiveQuadTo(21.6f, 9.38f)
                        quadToRelative(0.23f, 0.8f, -0.19f, 1.51f)
                        reflectiveQuadTo(20.2f, 11.83f)
                        lineTo(4.75f, 16f)
                        close()
                    }
                }
                .build()
        return _flight_takeoff!!
    }

private var _flight_takeoff: ImageVector? = null
