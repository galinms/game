package com.yellog;

import com.yellog.EGL.EGLHelper;
import org.lwjgl.LWJGLException;

public class Main {

    public static void main(String[] args) throws LWJGLException {

        EGLHelper.core = new Core();

        EGLHelper.settings.enableBlend = true;
        EGLHelper.settings.enableTextures2D = true;

        EGLHelper.load();
        EGLHelper.run();

    }

//    public static class Core extends AbstractCore {
//
//        @Override
//        public void load() {
//            w = EGLHelper.settings.mode.getWidth();
//            EGLHelper.mouseInfo.addFirstTickListener(0, listener1);
//            EGLHelper.mouseInfo.addFirstTickListener(1, listener2);
//
//            addKeyBind(up);
//            addKeyBind(down);
//        }
//
//        KeyBind up = new KeyBind(new KeyBind.Key(Keyboard.KEY_UP), this::up);
//        KeyBind down = new KeyBind(new KeyBind.Key(Keyboard.KEY_DOWN), this::down);
//
//        @Override
//        public void unload() {
//            EGLHelper.mouseInfo.removeFirstTickListener(0, listener1);
//            EGLHelper.mouseInfo.addFirstTickListener(1, listener2);
//
//            removeKeyBind(up);
//            removeKeyBind(down);
//        }
//
//        boolean isA = true;
//        Listener listener2 = () -> isA = !isA;
//
//        Equation eq1 = new Equation(100, 200);
//        Equation eq2 = new Equation(100, 200);
//        Listener listener1 = () -> {
//            eq1.updateXH();
//            eq2.updateXH();
//        };
//
//        Equation getEquation() {
//            if (isA) return eq1;
//            return eq2;
//        }
//
//        int w;
//
//        static int scale = 1;
//
//        void up() {
//            scale++;
//        }
//
//        void down() {
//            scale--;
//        }
//
//        @Override
//        public boolean update() {
//
//            EGL.drawString(10, 10, eq1.a + " " + eq1.x0 + " " + eq1.h);
//            EGL.drawString(10, 30, eq2.a + " " + eq2.x0 + " " + eq2.h);
//
//            EGL.drawString(10, 50, String.valueOf(scale));
//
//            Equation eq = getEquation();
//            eq.evalA();
//
//            GL11.glBegin(GL11.GL_LINES);
//
//            GL11.glVertex2d(0, eq1.evaluate(0));
//            for (double d = 0.1d; d < eq.x0; d += 0.1d) {
//                GL11.glVertex2d(d, eq1.evaluate(d));
//                GL11.glVertex2d(d, eq1.evaluate(d));
//            }
//
//            for (double d = eq.x0 + 0.1d; d < w - 0.1d; d += 0.1d) {
//                GL11.glVertex2d(d, eq2.evaluate(d));
//                GL11.glVertex2d(d, eq2.evaluate(d));
//            }
//            GL11.glVertex2d(w, eq2.evaluate(w));
//
//            GL11.glEnd();
//
//
//            return true;
//        }
//
//    }

//    static class Equation {
//
//        private int x0, h;
//        private double a, b, c;
//        private final Point2I mouse = EGLHelper.mouseInfo.position;
//
//        public Equation(int x0, int h) {
//            this.x0 = x0;
//            this.h = h;
//        }
//
//        private double x0x(double x) {
//            return Math.pow(x - x0, Core.scale);
//        }
//
//        public void updateXH() {
//            x0 = mouse.getX();
//            h = mouse.getY();
//        }
//
//        public void evalA() {
//            if (Core.scale > 2 && Core.scale%2 == 1) {
//                evalA3();
//                return;
//            }
//            a = (mouse.getY() - h)/x0x(mouse.getX());
//        }
//
//        private void evalA3() {
//            double scale = Core.scale;
//
//            double x1 = mouse.getX();
//            double y1 = mouse.getY();
//
//            double x2 = Utils.range(0.5d, new Point2D(x0, x1));
//            double y2 = -x2;
//
//            double x3 = x0;
//            double y3 = h;
//
//            double x13 = Math.pow(x1, scale);
//            double x23 = Math.pow(x2, scale);
//            double x33 = Math.pow(x3, scale);
//
//            double b11 = (x33 - x23) / (x13 - x23);
//            double b12 = (y1 - y2) * b11;
//            double b1 = y3 - y2 - b12;
//
//            double b21 = x1-x2;
//            double b22 = x33 - x23;
//            double b23 = x13 - x23;
//            double b24 = b21 * b22 / b23;
//            double b2 = x3 - x2 - b24;
//
//            b = b1/b2;
//
//            double a11 = x1 - x2;
//            double a12 = b*a11;
//            double a1 = y1 - y2 - a12;
//
//            double a2 = x13 - x23;
//
//            a = a1/a2;
//
//            c = y3 - a*x33 - b*x3;
//        }
//
//        public double evaluate(double x) {
//            if (Core.scale > 2 && Core.scale%2 == 1) return evaluate3(x);
//            return a*x0x(x) + h;
//        }
//
//        private double evaluate3(double x) {
//            return a*x*x*x + b*x + c;
//        }
//
//    }

}