package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes4.dex */
public interface TileProvider {
    public static final Tile NO_TILE = new Tile(-1, -1, null);

    Tile getTile(int i10, int i11, int i12);
}