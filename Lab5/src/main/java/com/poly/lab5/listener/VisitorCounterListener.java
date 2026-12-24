    package com.poly.lab5.listener;

import com.poly.lab5.util.JpaUtil;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

@WebListener
public class VisitorCounterListener implements ServletContextListener, HttpSessionListener {
    private static final String VISITORS_ATTR = "visitors";
    private final Object lock = new Object();

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        int count = readCount(resolveStorageFile(ctx));
        ctx.setAttribute(VISITORS_ATTR, count);
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        ServletContext ctx = se.getSession().getServletContext();
        synchronized (lock) {
            Object val = ctx.getAttribute(VISITORS_ATTR);
            int count = (val instanceof Integer) ? (Integer) val : 0;
            ctx.setAttribute(VISITORS_ATTR, count + 1);
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // No-op: visitor count only increments on new sessions.
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContext ctx = sce.getServletContext();
        Object val = ctx.getAttribute(VISITORS_ATTR);
        int count = (val instanceof Integer) ? (Integer) val : 0;
        writeCount(resolveStorageFile(ctx), count);
        JpaUtil.shutdown();
    }

    private File resolveStorageFile(ServletContext ctx) {
        String realPath = ctx.getRealPath("/WEB-INF/visitors.txt");
        if (realPath != null) {
            return new File(realPath);
        }
        return new File(System.getProperty("java.io.tmpdir"), "lab5_visitors.txt");
    }

    private int readCount(File file) {
        if (!file.exists()) {
            return 0;
        }
        try {
            String raw = Files.readString(file.toPath(), StandardCharsets.UTF_8).trim();
            return raw.isEmpty() ? 0 : Integer.parseInt(raw);
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    private void writeCount(File file, int count) {
        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            Files.writeString(file.toPath(), String.valueOf(count), StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
