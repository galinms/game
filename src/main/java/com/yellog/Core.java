package com.yellog;

import com.yellog.EGL.EGL;
import com.yellog.EGL.Timer;
import com.yellog.EGL.menus.EButton;
import com.yellog.EGL.menus.IButtonListener;
import com.yellog.point.point2.Point2D;

import java.util.ArrayList;
import java.util.List;

public class Core implements com.yellog.EGL.Core, IButtonListener {

    @Override
    public void load() {

        for (int i = 0; i < Account.upgrades.size(); i++) buttons.add(new EButton(new Point2D(100, 100 + 60*i), new Point2D(100, 50), i, this));

    }

    @Override
    public void unload() {
        buttons.clear();
    }

    double size = 50;
    Point2D p1 = new Point2D(windowSize.getX(), windowSize.getY()).div(2, 2).sub(size, size);

    EButton clickButton = new EButton(p1, new Point2D(100, 100), -1, this);

    List<EButton> buttons = new ArrayList<>();

    Timer update = new Timer(1000L, Account::update);

    @Override
    public boolean update() {

        update.update();

        if (clicking) Account.click();

        String s = String.format("Count = %.0f", Account.money);
        EGL.drawString((windowSize.getX() - EGL.font.getWidth(s))/2, 100, s);

        clickButton.update();
        clickButton.draw();

        for (int i = 0; i < Account.ups; i++) {
            EButton b = buttons.get(i);
            b.setText(Account.upgrades.get(i).toString());

            b.update();
            b.draw();
        }

        return true;
    }

    boolean clicking = false;

    @Override
    public void buttonDown(int id) {
        if (id == -1) clicking = true;
    }

    @Override
    public void buttonUp(int id) {
        if (id == -1) clicking = false;
        else Account.upgrades.get(id).purchase();
    }

}
