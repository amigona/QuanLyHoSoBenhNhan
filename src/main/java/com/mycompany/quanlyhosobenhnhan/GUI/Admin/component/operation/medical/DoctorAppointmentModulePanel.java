package com.mycompany.quanlyhosobenhnhan.GUI.Admin.component.operation.medical;

import java.awt.CardLayout;

import javax.swing.JPanel;

import com.mycompany.quanlyhosobenhnhan.util.DashboardContentPanel;
import com.mycompany.quanlyhosobenhnhan.util.NavigationGuard;

import net.miginfocom.swing.MigLayout;

public class DoctorAppointmentModulePanel extends DashboardContentPanel implements NavigationGuard {
    private static final String LIST_CARD = "LIST";
    private static final String EXAMINATION_CARD = "EXAMINATION";

    private final CardLayout cardLayout = new CardLayout();

    private JPanel contentPanel;
    private DoctorAppointmentListPanel appointmentListPanel;
    private DoctorExaminationPanel examinationPanel;
    private String currentCard = LIST_CARD;

    public DoctorAppointmentModulePanel() {
        initUI();
        showAppointmentList();
    }

    private void initUI() {
        setLayout(new MigLayout("fill, insets 0", "[grow, fill]", "[grow, fill]"));

        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false);
        add(contentPanel, "grow");
    }

    private void showAppointmentList() {
        if (appointmentListPanel != null) {
            contentPanel.remove(appointmentListPanel);
        }

        appointmentListPanel = new DoctorAppointmentListPanel(this::showExaminationPanel);
        contentPanel.add(appointmentListPanel, LIST_CARD);
        cardLayout.show(contentPanel, LIST_CARD);
        currentCard = LIST_CARD;
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showExaminationPanel(int appointmentId) {
        if (examinationPanel != null) {
            contentPanel.remove(examinationPanel);
        }

        examinationPanel = new DoctorExaminationPanel(appointmentId);
        examinationPanel.setCancelHandler(this::showAppointmentList);
        contentPanel.add(examinationPanel, EXAMINATION_CARD);
        cardLayout.show(contentPanel, EXAMINATION_CARD);
        currentCard = EXAMINATION_CARD;
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    @Override
    public boolean canNavigateAway() {
        if (!EXAMINATION_CARD.equals(currentCard) || examinationPanel == null) {
            return true;
        }
        return examinationPanel.confirmResetExamination();
    }
}
