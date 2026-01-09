package com.ticket.system.listener;

import com.ticket.system.service.SLAService;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.util.Timer;
import java.util.TimerTask;

@WebListener
public class SLAJobListener implements ServletContextListener {

    private Timer timer;

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        timer = new Timer(true);

        timer.scheduleAtFixedRate(new TimerTask() {
    @Override
    public void run() {
        try {
            Thread.sleep(10000); // wait 10 sec after server start
            new SLAService().checkAndEscalateTickets();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}, 10000, 5 * 60 * 1000);

        System.out.println("SLA Escalation Job Started");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        timer.cancel();
    }
}
