.class final enum Lnet/time4j/format/expert/f0;
.super Ljava/lang/Enum;
.source "TimezoneElement.java"

# interfaces
.implements Lnet/time4j/engine/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/format/expert/f0;",
        ">;",
        "Lnet/time4j/engine/q<",
        "Lnet/time4j/tz/k;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/format/expert/f0;

.field public static final enum TIMEZONE_ID:Lnet/time4j/format/expert/f0;

.field public static final enum TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/f0;

    .line 3
    const-string v1, "TIMEZONE_ID"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 11
    new-instance v1, Lnet/time4j/format/expert/f0;

    .line 13
    const-string v2, "TIMEZONE_OFFSET"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 21
    filled-new-array {v0, v1}, [Lnet/time4j/format/expert/f0;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lnet/time4j/format/expert/f0;->$VALUES:[Lnet/time4j/format/expert/f0;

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

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/format/expert/f0;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/format/expert/f0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/format/expert/f0;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/format/expert/f0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/f0;->$VALUES:[Lnet/time4j/format/expert/f0;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/format/expert/f0;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/format/expert/f0;

    .line 9
    return-object v0
.end method


# virtual methods
.method public F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Lnet/time4j/engine/p;->x()Lnet/time4j/tz/k;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p2}, Lnet/time4j/engine/p;->x()Lnet/time4j/tz/k;

    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p2}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public S(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 8
    move-result-object p1

    .line 9
    const-string v0, "L_zone"

    .line 11
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/String;

    .line 17
    if-nez p1, :cond_0

    .line 19
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    :cond_0
    return-object p1
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/expert/f0;->d()Lnet/time4j/tz/k;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public a()Lnet/time4j/tz/k;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/f;->AHEAD_OF_UTC:Lnet/time4j/tz/f;

    .line 3
    const/16 v1, 0xe

    .line 5
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->q(Lnet/time4j/tz/f;I)Lnet/time4j/tz/p;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/p;

    .line 3
    check-cast p2, Lnet/time4j/engine/p;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/format/expert/f0;->F0(Lnet/time4j/engine/p;Lnet/time4j/engine/p;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public d()Lnet/time4j/tz/k;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/f;->BEHIND_UTC:Lnet/time4j/tz/f;

    .line 3
    const/16 v1, 0xe

    .line 5
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->q(Lnet/time4j/tz/f;I)Lnet/time4j/tz/p;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lnet/time4j/tz/k;

    .line 3
    return-object v0
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public s0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public x()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/expert/f0;->a()Lnet/time4j/tz/k;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
