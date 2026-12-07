.class public final enum Lcom/bumptech/glide/load/resource/bitmap/o$g;
.super Ljava/lang/Enum;
.source "DownsampleStrategy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/resource/bitmap/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/bumptech/glide/load/resource/bitmap/o$g;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/bumptech/glide/load/resource/bitmap/o$g;

.field public static final enum MEMORY:Lcom/bumptech/glide/load/resource/bitmap/o$g;

.field public static final enum QUALITY:Lcom/bumptech/glide/load/resource/bitmap/o$g;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 3
    const-string v1, "MEMORY"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o$g;->MEMORY:Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 11
    new-instance v1, Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 13
    const-string v2, "QUALITY"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/bumptech/glide/load/resource/bitmap/o$g;->QUALITY:Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 21
    filled-new-array {v0, v1}, [Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/bumptech/glide/load/resource/bitmap/o$g;->$VALUES:[Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/bumptech/glide/load/resource/bitmap/o$g;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/bumptech/glide/load/resource/bitmap/o$g;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/o$g;->$VALUES:[Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 3
    invoke-virtual {v0}, [Lcom/bumptech/glide/load/resource/bitmap/o$g;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 9
    return-object v0
.end method
