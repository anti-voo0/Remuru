.class final Landroidx/media3/extractor/mp4/b$h;
.super Ljava/lang/Object;
.source "BoxParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/mp4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "h"
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field public final a:[Landroidx/media3/extractor/mp4/z;

.field public b:Landroidx/media3/common/m0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-array p1, p1, [Landroidx/media3/extractor/mp4/z;

    .line 6
    iput-object p1, p0, Landroidx/media3/extractor/mp4/b$h;->a:[Landroidx/media3/extractor/mp4/z;

    .line 8
    const/4 p1, 0x0

    .line 9
    iput p1, p0, Landroidx/media3/extractor/mp4/b$h;->d:I

    .line 11
    return-void
.end method
