package xdm.app.ui.components

import xdm.app.utils.px
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.RenderingHints
import javax.swing.JPanel

/**
 * Row background of the Classic list: a rounded accent card across the whole row for a selected row,
 * and a subtle rounded card for hovered rows.
 */
class RowWashPanel : JPanel() {
    var selected = false
    var hovered = false

    override fun paintComponent(g: Graphics) {
        g.color = AppTheme.listBackground
        g.fillRect(0, 0, width, height)
        if (!selected && !hovered) return
        val g2 = g.create() as Graphics2D
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
        val x = 6.px
        // The row's bottom border is the gap between rows; keep the card off it.
        val w = width - 2 * x
        val h = height - 4.px
        val arc = 14.px
        g2.color = if (selected) AppTheme.listSelectionBackground else AppTheme.listHoverBackground
        g2.fillRoundRect(x, 0, w, h, arc, arc)
        val strokeColor = if (selected) {
            val a = AppTheme.accent
            Color(a.red, a.green, a.blue, 96)
        } else {
            val b = AppTheme.sidebarBorder
            Color(b.red, b.green, b.blue, 140)
        }
        g2.color = strokeColor
        g2.stroke = BasicStroke(1f)
        g2.drawRoundRect(x, 0, w - 1, h - 1, arc, arc)
        g2.dispose()
    }
}
