.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;
.super Ljava/lang/Object;
.source "UncheckedBooleanSupplier.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;


# static fields
.field public static final FALSE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

.field public static final TRUE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;->FALSE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier$2;

    .line 10
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier$2;-><init>()V

    .line 13
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;->TRUE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

    .line 15
    return-void
.end method


# virtual methods
.method public abstract get()Z
.end method
