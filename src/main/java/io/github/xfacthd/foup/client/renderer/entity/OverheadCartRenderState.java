package io.github.xfacthd.foup.client.renderer.entity;

import io.github.xfacthd.foup.common.entity.OverheadCartState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

public final class OverheadCartRenderState extends EntityRenderState {
    float yRot;
    boolean hasFoup;
    OverheadCartState state;
    int actionStart;
    int actionDuration;
    float hoistOffset;
    final ItemStackRenderState foupContent = new ItemStackRenderState();
    int foupContentSize;
}
