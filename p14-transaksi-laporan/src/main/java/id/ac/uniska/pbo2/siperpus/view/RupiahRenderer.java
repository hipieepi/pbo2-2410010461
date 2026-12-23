package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Angka tetap angka di model, hanya tampilannya yang berupa rupiah.
 *
 * @author Elvira
 */
public class RupiahRenderer extends DefaultTableCellRenderer {
    public RupiahRenderer() {
        setHorizontalAlignment(RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai instanceof Long n ? Format.rupiah(n) : "");
    }
}
