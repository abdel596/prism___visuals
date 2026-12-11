package com.abdel.prism.gui;

import com.abdel.prism.PrismClient;
import com.abdel.prism.config.Category;
import com.abdel.prism.config.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class PrismMenuScreen extends Screen {
    private Category currentCategory = Category.VISUALS;

    public PrismMenuScreen() {
        super(Text.literal("Prism Visuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xB00E0A18);

        // Верхняя панель отделов
        int tabX = 24;
        int tabY = 18;
        for (Category category : Category.values()) {
            String label = category.getLabel();
            boolean active = (category == currentCategory);
            context.drawTextWithShadow(
                    this.textRenderer,
                    label,
                    tabX,
                    tabY,
                    active ? 0xFFFFFFFF : 0xFF887FA3
            );
            if (active) {
                context.fill(tabX, tabY + 12, tabX + this.textRenderer.getWidth(label), tabY + 14, 0xFF7C4DFF);
            }
            tabX += this.textRenderer.getWidth(label) + 28;
        }

        // Кнопка HUD Editor справа сверху
        String editBtn = "[ Edit HUD ]";
        int editW = this.textRenderer.getWidth(editBtn) + 12;
        int editX = this.width - editW - 24;
        context.fill(editX, 14, editX + editW, 30, 0xCC221838);
        context.drawTextWithShadow(this.textRenderer, editBtn, editX + 6, 18, 0xFFD9CEFF);

        // Карточки модулей в 2 колонки
        List<Module> list = PrismClient.getModules().getByCategory(currentCategory);
        int startX = 24;
        int startY = 50;
        int gapX = 16;
        int gapY = 10;
        int cardW = (this.width - startX * 2 - gapX) / 2;
        int cardH = 34;

        for (int i = 0; i < list.size(); i++) {
            Module module = list.get(i);
            int col = i % 2;
            int row = i / 2;
            int x = startX + col * (cardW + gapX);
            int y = startY + row * (cardH + gapY);

            context.fill(x, y, x + cardW, y + cardH, module.isEnabled() ? 0xCC221838 : 0xA6171226);
            context.drawTextWithShadow(
                    this.textRenderer,
                    module.getName(),
                    x + 12,
                    y + 13,
                    module.isEnabled() ? 0xFFF4F0FF : 0xFF8C82A6
            );

            int swW = 24;
            int swH = 12;
            int swX = x + cardW - swW - 12;
            int swY = y + (cardH - swH) / 2;
            context.fill(swX, swY, swX + swW, swY + swH, module.isEnabled() ? 0xFF7C4DFF : 0xFF39314D);

            int knobX = module.isEnabled() ? (swX + swW - 10) : (swX + 2);
            context.fill(knobX, swY + 2, knobX + 8, swY + 10, 0xFFFFFFFF);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            String editBtn = "[ Edit HUD ]";
            int editW = this.textRenderer.getWidth(editBtn) + 12;
            int editX = this.width - editW - 24;
            if (mouseX >= editX && mouseX <= editX + editW && mouseY >= 14 && mouseY <= 30) {
                if (this.client != null) {
                    this.client.setScreen(new HudEditScreen());
                }
                return true;
            }

            int tabX = 24;
            int tabY = 18;
            for (Category category : Category.values()) {
                int w = this.textRenderer.getWidth(category.getLabel()) + 20;
                if (mouseX >= tabX && mouseX <= tabX + w && mouseY >= tabY - 4 && mouseY <= tabY + 18) {
                    currentCategory = category;
                    return true;
                }
                tabX += this.textRenderer.getWidth(category.getLabel()) + 28;
            }

            List<Module> list = PrismClient.getModules().getByCategory(currentCategory);
            int startX = 24;
            int startY = 50;
            int gapX = 16;
            int gapY = 10;
            int cardW = (this.width - startX * 2 - gapX) / 2;
            int cardH = 34;

            for (int i = 0; i < list.size(); i++) {
                Module module = list.get(i);
                int col = i % 2;
                int row = i / 2;
                int x = startX + col * (cardW + gapX);
                int y = startY + row * (cardH + gapY);

                if (mouseX >= x && mouseX <= x + cardW && mouseY >= y && mouseY <= y + cardH) {
                    module.toggle();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
