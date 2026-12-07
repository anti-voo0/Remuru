.class Lcom/hivemq/client/internal/util/Ranges$Range;
.super Ljava/lang/Object;
.source "Ranges.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/util/Ranges;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Range"
.end annotation


# instance fields
.field end:I

.field next:Lcom/hivemq/client/internal/util/Ranges$Range;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field start:I


# direct methods
.method constructor <init>(II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    .line 3
    iput p2, p0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    return-void
.end method

.method constructor <init>(IILcom/hivemq/client/internal/util/Ranges$Range;)V
    .locals 0
    .param p3    # Lcom/hivemq/client/internal/util/Ranges$Range;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput p1, p0, Lcom/hivemq/client/internal/util/Ranges$Range;->start:I

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/util/Ranges$Range;->end:I

    .line 7
    iput-object p3, p0, Lcom/hivemq/client/internal/util/Ranges$Range;->next:Lcom/hivemq/client/internal/util/Ranges$Range;

    return-void
.end method
