.class public interface abstract Landroidx/compose/material3/kb;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008g\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00028&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\tR\u0016\u0010\u000c\u001a\u0004\u0018\u00010\u00028&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\tR\u001c\u0010\u0011\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u001c\u0010\u0017\u001a\u00020\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001eR\u0018\u0010$\u001a\u00060 j\u0002`!8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006%\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/material3/kb;",
        "",
        "",
        "startDateMillis",
        "endDateMillis",
        "",
        "i",
        "(Ljava/lang/Long;Ljava/lang/Long;)V",
        "k",
        "()Ljava/lang/Long;",
        "selectedStartDateMillis",
        "h",
        "selectedEndDateMillis",
        "f",
        "()J",
        "a",
        "(J)V",
        "displayedMonthMillis",
        "Landroidx/compose/material3/hd;",
        "e",
        "()I",
        "d",
        "(I)V",
        "displayMode",
        "Lkotlin/ranges/IntRange;",
        "c",
        "()Lkotlin/ranges/IntRange;",
        "yearRange",
        "Landroidx/compose/material3/xw;",
        "b",
        "()Landroidx/compose/material3/xw;",
        "selectableDates",
        "Ljava/util/Locale;",
        "Landroidx/compose/material3/CalendarLocale;",
        "getLocale",
        "()Ljava/util/Locale;",
        "locale",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract a(J)V
.end method

.method public abstract b()Landroidx/compose/material3/xw;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract c()Lkotlin/ranges/IntRange;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract d(I)V
.end method

.method public abstract e()I
.end method

.method public abstract f()J
.end method

.method public abstract getLocale()Ljava/util/Locale;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract h()Ljava/lang/Long;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract i(Ljava/lang/Long;Ljava/lang/Long;)V
    .param p1    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract k()Ljava/lang/Long;
    .annotation build Lqd/m;
    .end annotation
.end method
