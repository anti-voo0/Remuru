.class public final enum Lnet/time4j/calendar/d0;
.super Ljava/lang/Enum;
.source "KoreanEra.java"

# interfaces
.implements Lnet/time4j/engine/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/d0$d;,
        Lnet/time4j/calendar/d0$e;,
        Lnet/time4j/calendar/d0$c;,
        Lnet/time4j/calendar/d0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/d0;",
        ">;",
        "Lnet/time4j/engine/j;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/d0;

.field public static final enum DANGI:Lnet/time4j/calendar/d0;


# instance fields
.field private final transient eraElement:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/calendar/d0;",
            ">;"
        }
    .end annotation
.end field

.field private final transient yearOfEraElement:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/d0;

    .line 3
    const-string v1, "DANGI"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lnet/time4j/calendar/d0;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/calendar/d0;->DANGI:Lnet/time4j/calendar/d0;

    .line 11
    filled-new-array {v0}, [Lnet/time4j/calendar/d0;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lnet/time4j/calendar/d0;->$VALUES:[Lnet/time4j/calendar/d0;

    .line 17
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
    new-instance p1, Lnet/time4j/calendar/d0$b;

    .line 6
    const/4 p2, 0x0

    .line 7
    invoke-direct {p1, p2}, Lnet/time4j/calendar/d0$b;-><init>(Lnet/time4j/calendar/d0$a;)V

    .line 10
    iput-object p1, p0, Lnet/time4j/calendar/d0;->eraElement:Lnet/time4j/engine/q;

    .line 12
    new-instance p1, Lnet/time4j/calendar/d0$e;

    .line 14
    invoke-direct {p1, p2}, Lnet/time4j/calendar/d0$e;-><init>(Lnet/time4j/calendar/d0$a;)V

    .line 17
    iput-object p1, p0, Lnet/time4j/calendar/d0;->yearOfEraElement:Lnet/time4j/engine/q;

    .line 19
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/d0;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/d0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/d0;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/d0;->$VALUES:[Lnet/time4j/calendar/d0;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/d0;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/d0;

    .line 9
    return-object v0
.end method


# virtual methods
.method a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/calendar/d0;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "G"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/d0;->eraElement:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method public b(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 3
    invoke-virtual {p0, p1, v0}, Lnet/time4j/calendar/d0;->c(Ljava/util/Locale;Lnet/time4j/format/x;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Ljava/util/Locale;Lnet/time4j/format/x;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "dangi"

    .line 3
    invoke-static {v0, p1}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lnet/time4j/format/b;->c(Lnet/time4j/format/x;)Lnet/time4j/format/u;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p0}, Lnet/time4j/format/u;->g(Ljava/lang/Enum;)Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method d()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "y"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/calendar/d0;->yearOfEraElement:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method
