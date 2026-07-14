package com.transit_trouble.screens.game;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.transit_trouble.models.utils.Direction;

import java.util.EnumMap;

public class TrafficLightDialog extends Dialog {

    private final Stage stage;

    private final EnumMap<Direction, TextField> fields = new EnumMap<>(Direction.class);

    private OnSubmitListener listener;

    public interface OnSubmitListener {
        void onSubmit(EnumMap<Direction, Integer> values);
    }

    public void setOnSubmitListener(OnSubmitListener listener) {
        this.listener = listener;
    }

    public TrafficLightDialog(Stage stage, Skin skin) {
        super("Place traffic light", skin);

        this.stage = stage;

        setModal(true);
        setMovable(false);

        getTitleLabel().setAlignment(Align.center);

        getButtonTable().defaults()
                .width(200)
                .height(40)
                .pad(10);

        button("OK", "ok");

        pack();
    }

    private void rebuildUI(EnumMap<Direction, Boolean> canGoTo) {

        fields.clear();

        Table content = getContentTable();
        content.clear();

        content.defaults().pad(8);

        for (Direction dir : Direction.values()) {

            if (!Boolean.TRUE.equals(canGoTo.get(dir))) continue;

            Label label = new Label(dir.name(), getSkin());
            TextField field = new TextField("3", getSkin());

            field.setTextFieldFilter(new TextField.TextFieldFilter.DigitsOnlyFilter());

            fields.put(dir, field);

            content.add(label).left();
            content.add(field).width(150);
            content.row();
        }
    }

    @Override
    protected void result(Object object) {

        if ("ok".equals(object)) {

            EnumMap<Direction, Integer> result = new EnumMap<>(Direction.class);

            for (var entry : fields.entrySet()) {

                String text = entry.getValue().getText();
                if (text == null || text.isEmpty()) continue;

                result.put(entry.getKey(), Integer.parseInt(text));
            }

            if (listener != null) {
                listener.onSubmit(result);
            }

            hide();
        }
    }

    public void open(EnumMap<Direction, Boolean> canGoTo) {
        rebuildUI(canGoTo);
        show(stage);
    }
}