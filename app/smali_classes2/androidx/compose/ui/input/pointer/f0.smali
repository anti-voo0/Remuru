.class public final Landroidx/compose/ui/input/pointer/f0;
.super Ljava/lang/Object;
.source "PointerEvent.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u000e\n\u0002\u00087\u0008\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\n\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0016Bq\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\n\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0017Be\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0018B]\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0019BS\u0008\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0015\u0010\u001cB\u0087\u0001\u0008\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0008\u0012\u0006\u0010\u000f\u001a\u00020\u0008\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010 \u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010!J\r\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008#\u0010$Ji\u0010)\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008)\u0010*Jg\u0010+\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u0008+\u0010,Jq\u0010-\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0006\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008-\u0010.Jq\u0010/\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u0008/\u00100Jw\u00101\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u00081\u00102J\u0081\u0001\u00103\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u000e\u0008\u0002\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u00083\u00104J\u0095\u0001\u00105\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010%\u001a\u00020\u00042\u0008\u0008\u0002\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010\'\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010(\u001a\u00020\u00042\u0008\u0008\u0002\u0010\r\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u000e\u0008\u0002\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0013\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0006\u00a2\u0006\u0004\u00085\u00106J\u000f\u00108\u001a\u000207H\u0016\u00a2\u0006\u0004\u00088\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010:\u001a\u0004\u0008;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008-\u0010:\u001a\u0004\u0008=\u0010<R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008>\u0010:\u001a\u0004\u0008?\u0010<R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010@\u001a\u0004\u0008A\u0010BR\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010FR\u0017\u0010\u000c\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010:\u001a\u0004\u0008G\u0010<R\u0017\u0010\r\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u0010:\u001a\u0004\u0008I\u0010<R\u0017\u0010\u000e\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010@\u001a\u0004\u0008J\u0010BR\u0017\u0010\u0011\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010NR\u0017\u0010\u0012\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u0010:\u001a\u0004\u0008D\u0010<R\u0017\u0010\u0013\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008O\u0010D\u001a\u0004\u0008P\u0010FR\u0017\u0010\u0014\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00085\u0010:\u001a\u0004\u0008Q\u0010<R\u001e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010SR\"\u0010 \u001a\u00020\u00068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00083\u0010:\u001a\u0004\u0008U\u0010<\"\u0004\u0008V\u0010WR\"\u0010\\\u001a\u00020\u00088\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010@\u001a\u0004\u0008Y\u0010B\"\u0004\u0008Z\u0010[R\"\u0010`\u001a\u00020\u00088\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008]\u0010@\u001a\u0004\u0008^\u0010B\"\u0004\u0008_\u0010[R$\u0010g\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008a\u0010b\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR\u001e\u0010i\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008c\u0010h\u0012\u0004\u0008L\u0010$R\u001a\u0010\u001b\u001a\u00020\u001a8FX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u0008a\u0010$\u001a\u0004\u0008]\u0010jR\u0017\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d8F\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010lR\u0011\u0010m\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010B\u00a8\u0006n"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/f0;",
        "",
        "Landroidx/compose/ui/input/pointer/e0;",
        "id",
        "",
        "uptimeMillis",
        "Lo0/g;",
        "position",
        "",
        "pressed",
        "",
        "pressure",
        "previousUptimeMillis",
        "previousPosition",
        "previousPressed",
        "isInitiallyConsumed",
        "Landroidx/compose/ui/input/pointer/t0;",
        "type",
        "scrollDelta",
        "scaleFactor",
        "panOffset",
        "<init>",
        "(JJJZFJJZZIJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(JJJZJJZZIJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(JJJZFJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "(JJJZJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/input/pointer/d;",
        "consumed",
        "(JJJZJJZLandroidx/compose/ui/input/pointer/d;ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "Landroidx/compose/ui/input/pointer/e;",
        "historical",
        "originalEventPosition",
        "(JJJZFJJZZILjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "a",
        "()V",
        "currentTime",
        "currentPosition",
        "currentPressed",
        "previousTime",
        "d",
        "(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)Landroidx/compose/ui/input/pointer/f0;",
        "f",
        "(JJJZJJZIJ)Landroidx/compose/ui/input/pointer/f0;",
        "b",
        "(JJJZJJZLandroidx/compose/ui/input/pointer/d;IJ)Landroidx/compose/ui/input/pointer/f0;",
        "j",
        "(JJJZFJJZIJ)Landroidx/compose/ui/input/pointer/f0;",
        "h",
        "(JJJZJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;",
        "n",
        "(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;",
        "l",
        "(JJJZFJJZILjava/util/List;JFJ)Landroidx/compose/ui/input/pointer/f0;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "J",
        "u",
        "()J",
        "H",
        "c",
        "x",
        "Z",
        "z",
        "()Z",
        "e",
        "F",
        "A",
        "()F",
        "D",
        "g",
        "B",
        "C",
        "i",
        "I",
        "G",
        "()I",
        "k",
        "E",
        "w",
        "m",
        "Ljava/util/List;",
        "_historical",
        "v",
        "M",
        "(J)V",
        "o",
        "s",
        "L",
        "(Z)V",
        "downChange",
        "p",
        "y",
        "N",
        "positionChange",
        "q",
        "Landroidx/compose/ui/input/pointer/f0;",
        "r",
        "()Landroidx/compose/ui/input/pointer/f0;",
        "K",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "consumedDelegate",
        "Landroidx/compose/ui/input/pointer/d;",
        "_consumed",
        "()Landroidx/compose/ui/input/pointer/d;",
        "t",
        "()Ljava/util/List;",
        "isConsumed",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final s:I


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:Z

.field private final e:F

.field private final f:J

.field private final g:J

.field private final h:Z

.field private final i:I

.field private final j:J

.field private final k:F

.field private final l:J

.field private m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:J

.field private o:Z

.field private p:Z

.field private q:Landroidx/compose/ui/input/pointer/f0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private r:Landroidx/compose/ui/input/pointer/d;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JJJZFJJZZIJ)V
    .locals 23

    .prologue
    const/16 v21, 0x1800

    const/16 v22, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-wide/from16 v5, p5

    move/from16 v7, p7

    move/from16 v8, p8

    move-wide/from16 v9, p9

    move-wide/from16 v11, p11

    move/from16 v13, p13

    move/from16 v14, p14

    move/from16 v15, p15

    move-wide/from16 v16, p16

    .line 48
    invoke-direct/range {v0 .. v22}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method private constructor <init>(JJJZFJJZZIJFJ)V
    .locals 0

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 13
    iput-wide p3, p0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 14
    iput-wide p5, p0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 15
    iput-boolean p7, p0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 16
    iput p8, p0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 17
    iput-wide p9, p0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 18
    iput-wide p11, p0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 19
    iput-boolean p13, p0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    move p1, p15

    .line 20
    iput p1, p0, Landroidx/compose/ui/input/pointer/f0;->i:I

    move-wide/from16 p1, p16

    .line 21
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/f0;->j:J

    move/from16 p1, p18

    .line 22
    iput p1, p0, Landroidx/compose/ui/input/pointer/f0;->k:F

    move-wide/from16 p1, p19

    .line 23
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 24
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Lo0/g;->c()J

    move-result-wide p1

    .line 26
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 27
    iput-boolean p14, p0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 28
    iput-boolean p14, p0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    return-void
.end method

.method public constructor <init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 23

    .prologue
    move/from16 v0, p21

    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_0

    .line 29
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    move-result v1

    move/from16 v17, v1

    goto :goto_0

    :cond_0
    move/from16 v17, p15

    :goto_0
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_1

    .line 31
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v1

    move-wide/from16 v18, v1

    goto :goto_1

    :cond_1
    move-wide/from16 v18, p16

    :goto_1
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_2

    const/high16 v1, 0x3f800000    # 1.0f

    move/from16 v20, v1

    goto :goto_2

    :cond_2
    move/from16 v20, p18

    :goto_2
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_3

    .line 33
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v0

    move-wide/from16 v21, v0

    :goto_3
    move-object/from16 v2, p0

    move-wide/from16 v3, p1

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move/from16 v9, p7

    move/from16 v10, p8

    move-wide/from16 v11, p9

    move-wide/from16 v13, p11

    move/from16 v15, p13

    move/from16 v16, p14

    goto :goto_4

    :cond_3
    move-wide/from16 v21, p19

    goto :goto_3

    .line 35
    :goto_4
    invoke-direct/range {v2 .. v22}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJ)V

    return-void
.end method

.method public synthetic constructor <init>(JJJZFJJZZIJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p20}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJ)V

    return-void
.end method

.method public constructor <init>(JJJZFJJZZIJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 20

    .prologue
    move/from16 v0, p18

    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_0

    .line 43
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    move-result v1

    move/from16 v17, v1

    goto :goto_0

    :cond_0
    move/from16 v17, p15

    :goto_0
    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_1

    .line 45
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v0

    move-wide/from16 v18, v0

    :goto_1
    move-object/from16 v2, p0

    move-wide/from16 v3, p1

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move/from16 v9, p7

    move/from16 v10, p8

    move-wide/from16 v11, p9

    move-wide/from16 v13, p11

    move/from16 v15, p13

    move/from16 v16, p14

    goto :goto_2

    :cond_1
    move-wide/from16 v18, p16

    goto :goto_1

    .line 47
    :goto_2
    invoke-direct/range {v2 .. v19}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJ)V

    return-void
.end method

.method public synthetic constructor <init>(JJJZFJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 2
    invoke-direct/range {p0 .. p17}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJ)V

    return-void
.end method

.method private constructor <init>(JJJZFJJZZILjava/util/List;JFJJ)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZFJJZZI",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;JFJJ)V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-wide/from16 v5, p5

    move/from16 v7, p7

    move/from16 v8, p8

    move-wide/from16 v9, p9

    move-wide/from16 v11, p11

    move/from16 v13, p13

    move/from16 v14, p14

    move/from16 v15, p15

    move-wide/from16 v16, p17

    move/from16 v18, p19

    move-wide/from16 v19, p20

    .line 3
    invoke-direct/range {v0 .. v20}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJ)V

    move-object/from16 v1, p16

    .line 4
    iput-object v1, v0, Landroidx/compose/ui/input/pointer/f0;->m:Ljava/util/List;

    move-wide/from16 v1, p22

    .line 5
    iput-wide v1, v0, Landroidx/compose/ui/input/pointer/f0;->n:J

    return-void
.end method

.method public synthetic constructor <init>(JJJZFJJZZILjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 6
    invoke-direct/range {p0 .. p23}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJ)V

    return-void
.end method

.method private constructor <init>(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)V
    .locals 24

    .prologue
    .line 58
    invoke-virtual/range {p13 .. p13}, Landroidx/compose/ui/input/pointer/d;->a()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual/range {p13 .. p13}, Landroidx/compose/ui/input/pointer/d;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    move v15, v0

    goto :goto_2

    :cond_1
    :goto_1
    const/4 v0, 0x1

    goto :goto_0

    .line 59
    :goto_2
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v17

    const/16 v22, 0x1800

    const/16 v23, 0x0

    const/high16 v9, 0x3f800000    # 1.0f

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-wide/from16 v10, p8

    move-wide/from16 v12, p10

    move/from16 v14, p12

    move/from16 v16, p14

    .line 61
    invoke-direct/range {v1 .. v23}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(JJJZJJZLandroidx/compose/ui/input/pointer/d;IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    .prologue
    move/from16 v0, p15

    and-int/lit16 v0, v0, 0x100

    if-eqz v0, :cond_0

    .line 55
    sget-object v0, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    move-result v0

    move v15, v0

    :goto_0
    move-object/from16 v1, p0

    move-wide/from16 v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move-wide/from16 v9, p8

    move-wide/from16 v11, p10

    move/from16 v13, p12

    move-object/from16 v14, p13

    goto :goto_1

    :cond_0
    move/from16 v15, p14

    goto :goto_0

    .line 57
    :goto_1
    invoke-direct/range {v1 .. v15}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)V

    return-void
.end method

.method public synthetic constructor <init>(JJJZJJZLandroidx/compose/ui/input/pointer/d;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use another constructor with `scrollDelta` and without `ConsumedData` instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "this(id, uptimeMillis, position, pressed, previousUptimeMillis, previousPosition, previousPressed, consumed.downChange || consumed.positionChange, type, Offset.Zero)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 7
    invoke-direct/range {p0 .. p14}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)V

    return-void
.end method

.method private constructor <init>(JJJZJJZZIJ)V
    .locals 22

    .prologue
    const/16 v20, 0xc00

    const/16 v21, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-wide/from16 v5, p5

    move/from16 v7, p7

    move-wide/from16 v8, p8

    move-wide/from16 v10, p10

    move/from16 v12, p12

    move/from16 v13, p13

    move/from16 v14, p14

    move-wide/from16 v15, p15

    .line 54
    invoke-direct/range {v0 .. v21}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method private constructor <init>(JJJZJJZZIJFJ)V
    .locals 21

    .prologue
    const/high16 v8, 0x3f800000    # 1.0f

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-wide/from16 v5, p5

    move/from16 v7, p7

    move-wide/from16 v9, p8

    move-wide/from16 v11, p10

    move/from16 v13, p12

    move/from16 v14, p13

    move/from16 v15, p14

    move-wide/from16 v16, p15

    move/from16 v18, p17

    move-wide/from16 v19, p18

    .line 8
    invoke-direct/range {v0 .. v20}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJ)V

    return-void
.end method

.method public constructor <init>(JJJZJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 22

    .prologue
    move/from16 v0, p20

    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_0

    .line 36
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    move-result v1

    move/from16 v16, v1

    goto :goto_0

    :cond_0
    move/from16 v16, p14

    :goto_0
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_1

    .line 38
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v1

    move-wide/from16 v17, v1

    goto :goto_1

    :cond_1
    move-wide/from16 v17, p15

    :goto_1
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_2

    const/high16 v1, 0x3f800000    # 1.0f

    move/from16 v19, v1

    goto :goto_2

    :cond_2
    move/from16 v19, p17

    :goto_2
    and-int/lit16 v0, v0, 0x800

    if-eqz v0, :cond_3

    .line 40
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v0

    move-wide/from16 v20, v0

    :goto_3
    move-object/from16 v2, p0

    move-wide/from16 v3, p1

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move/from16 v9, p7

    move-wide/from16 v10, p8

    move-wide/from16 v12, p10

    move/from16 v14, p12

    move/from16 v15, p13

    goto :goto_4

    :cond_3
    move-wide/from16 v20, p18

    goto :goto_3

    .line 42
    :goto_4
    invoke-direct/range {v2 .. v21}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZZIJFJ)V

    return-void
.end method

.method public synthetic constructor <init>(JJJZJJZZIJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 9
    invoke-direct/range {p0 .. p19}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZZIJFJ)V

    return-void
.end method

.method public constructor <init>(JJJZJJZZIJILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 19

    .prologue
    move/from16 v0, p17

    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_0

    .line 49
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    move-result v1

    move/from16 v16, v1

    goto :goto_0

    :cond_0
    move/from16 v16, p14

    :goto_0
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_1

    .line 51
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    invoke-static {}, Lo0/g;->c()J

    move-result-wide v0

    move-wide/from16 v17, v0

    :goto_1
    move-object/from16 v2, p0

    move-wide/from16 v3, p1

    move-wide/from16 v5, p3

    move-wide/from16 v7, p5

    move/from16 v9, p7

    move-wide/from16 v10, p8

    move-wide/from16 v12, p10

    move/from16 v14, p12

    move/from16 v15, p13

    goto :goto_2

    :cond_1
    move-wide/from16 v17, p15

    goto :goto_1

    .line 53
    :goto_2
    invoke-direct/range {v2 .. v18}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZZIJ)V

    return-void
.end method

.method public synthetic constructor <init>(JJJZJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 10
    invoke-direct/range {p0 .. p16}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZJJZZIJ)V

    return-void
.end method

.method private static synthetic I()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic c(Landroidx/compose/ui/input/pointer/f0;JJJZJJZLandroidx/compose/ui/input/pointer/d;IJILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p17

    .line 5
    and-int/lit8 v2, v0, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v1, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v0, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v1, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v0, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v1, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v0, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-boolean v8, v1, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v9, v0, 0x10

    .line 43
    if-eqz v9, :cond_4

    .line 45
    iget-wide v9, v1, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-wide/from16 v9, p8

    .line 50
    :goto_4
    and-int/lit8 v11, v0, 0x20

    .line 52
    if-eqz v11, :cond_5

    .line 54
    iget-wide v11, v1, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v11, p10

    .line 59
    :goto_5
    and-int/lit8 v13, v0, 0x40

    .line 61
    if-eqz v13, :cond_6

    .line 63
    iget-boolean v13, v1, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move/from16 v13, p12

    .line 68
    :goto_6
    and-int/lit16 v14, v0, 0x100

    .line 70
    if-eqz v14, :cond_7

    .line 72
    iget v14, v1, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 74
    move v15, v14

    .line 75
    goto :goto_7

    .line 76
    :cond_7
    move/from16 v15, p14

    .line 78
    :goto_7
    and-int/lit16 v0, v0, 0x200

    .line 80
    if-eqz v0, :cond_8

    .line 82
    move-wide/from16 p1, v2

    .line 84
    iget-wide v2, v1, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 86
    move-wide/from16 v16, v2

    .line 88
    move-wide/from16 v2, p1

    .line 90
    :goto_8
    move-object/from16 v14, p13

    .line 92
    goto :goto_9

    .line 93
    :cond_8
    move-wide/from16 v16, p15

    .line 95
    goto :goto_8

    .line 96
    :goto_9
    invoke-virtual/range {v1 .. v17}, Landroidx/compose/ui/input/pointer/f0;->b(JJJZJJZLandroidx/compose/ui/input/pointer/d;IJ)Landroidx/compose/ui/input/pointer/f0;

    .line 99
    move-result-object v0

    .line 100
    return-object v0
.end method

.method public static synthetic e(Landroidx/compose/ui/input/pointer/f0;JJJZJJZLandroidx/compose/ui/input/pointer/d;IILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 14

    .prologue
    .line 1
    move/from16 v0, p15

    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-wide v1, p1

    .line 11
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 13
    if-eqz v3, :cond_1

    .line 15
    iget-wide v3, p0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    move-wide/from16 v3, p3

    .line 20
    :goto_1
    and-int/lit8 v5, v0, 0x4

    .line 22
    if-eqz v5, :cond_2

    .line 24
    iget-wide v5, p0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 26
    goto :goto_2

    .line 27
    :cond_2
    move-wide/from16 v5, p5

    .line 29
    :goto_2
    and-int/lit8 v7, v0, 0x8

    .line 31
    if-eqz v7, :cond_3

    .line 33
    iget-boolean v7, p0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 35
    goto :goto_3

    .line 36
    :cond_3
    move/from16 v7, p7

    .line 38
    :goto_3
    and-int/lit8 v8, v0, 0x10

    .line 40
    if-eqz v8, :cond_4

    .line 42
    iget-wide v8, p0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 44
    goto :goto_4

    .line 45
    :cond_4
    move-wide/from16 v8, p8

    .line 47
    :goto_4
    and-int/lit8 v10, v0, 0x20

    .line 49
    if-eqz v10, :cond_5

    .line 51
    iget-wide v10, p0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move-wide/from16 v10, p10

    .line 56
    :goto_5
    and-int/lit8 v12, v0, 0x40

    .line 58
    if-eqz v12, :cond_6

    .line 60
    iget-boolean v12, p0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 62
    goto :goto_6

    .line 63
    :cond_6
    move/from16 v12, p12

    .line 65
    :goto_6
    and-int/lit16 v13, v0, 0x80

    .line 67
    if-eqz v13, :cond_7

    .line 69
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->p()Landroidx/compose/ui/input/pointer/d;

    .line 72
    move-result-object v13

    .line 73
    goto :goto_7

    .line 74
    :cond_7
    move-object/from16 v13, p13

    .line 76
    :goto_7
    and-int/lit16 v0, v0, 0x100

    .line 78
    if-eqz v0, :cond_8

    .line 80
    iget v0, p0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 82
    move/from16 p15, v0

    .line 84
    :goto_8
    move-object p1, p0

    .line 85
    move-wide/from16 p2, v1

    .line 87
    move-wide/from16 p4, v3

    .line 89
    move-wide/from16 p6, v5

    .line 91
    move/from16 p8, v7

    .line 93
    move-wide/from16 p9, v8

    .line 95
    move-wide/from16 p11, v10

    .line 97
    move/from16 p13, v12

    .line 99
    move-object/from16 p14, v13

    .line 101
    goto :goto_9

    .line 102
    :cond_8
    move/from16 p15, p14

    .line 104
    goto :goto_8

    .line 105
    :goto_9
    invoke-virtual/range {p1 .. p15}, Landroidx/compose/ui/input/pointer/f0;->d(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)Landroidx/compose/ui/input/pointer/f0;

    .line 108
    move-result-object p0

    .line 109
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/input/pointer/f0;JJJZJJZIJILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p16

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-boolean v8, v0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v9, v1, 0x10

    .line 43
    if-eqz v9, :cond_4

    .line 45
    iget-wide v9, v0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-wide/from16 v9, p8

    .line 50
    :goto_4
    and-int/lit8 v11, v1, 0x20

    .line 52
    if-eqz v11, :cond_5

    .line 54
    iget-wide v11, v0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v11, p10

    .line 59
    :goto_5
    and-int/lit8 v13, v1, 0x40

    .line 61
    if-eqz v13, :cond_6

    .line 63
    iget-boolean v13, v0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move/from16 v13, p12

    .line 68
    :goto_6
    and-int/lit16 v14, v1, 0x80

    .line 70
    if-eqz v14, :cond_7

    .line 72
    iget v14, v0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move/from16 v14, p13

    .line 77
    :goto_7
    and-int/lit16 v1, v1, 0x100

    .line 79
    if-eqz v1, :cond_8

    .line 81
    move-wide v15, v2

    .line 82
    iget-wide v1, v0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 84
    move-wide/from16 p15, v1

    .line 86
    move-wide/from16 p2, v15

    .line 88
    :goto_8
    move-object/from16 p1, v0

    .line 90
    move-wide/from16 p4, v4

    .line 92
    move-wide/from16 p6, v6

    .line 94
    move/from16 p8, v8

    .line 96
    move-wide/from16 p9, v9

    .line 98
    move-wide/from16 p11, v11

    .line 100
    move/from16 p13, v13

    .line 102
    move/from16 p14, v14

    .line 104
    goto :goto_9

    .line 105
    :cond_8
    move-wide/from16 p15, p14

    .line 107
    move-wide/from16 p2, v2

    .line 109
    goto :goto_8

    .line 110
    :goto_9
    invoke-virtual/range {p1 .. p16}, Landroidx/compose/ui/input/pointer/f0;->f(JJJZJJZIJ)Landroidx/compose/ui/input/pointer/f0;

    .line 113
    move-result-object v0

    .line 114
    return-object v0
.end method

.method public static synthetic i(Landroidx/compose/ui/input/pointer/f0;JJJZJJZILjava/util/List;JILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p17

    .line 5
    and-int/lit8 v2, v0, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v1, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v0, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v1, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v0, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v1, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v0, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-boolean v8, v1, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v9, v0, 0x10

    .line 43
    if-eqz v9, :cond_4

    .line 45
    iget-wide v9, v1, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-wide/from16 v9, p8

    .line 50
    :goto_4
    and-int/lit8 v11, v0, 0x20

    .line 52
    if-eqz v11, :cond_5

    .line 54
    iget-wide v11, v1, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v11, p10

    .line 59
    :goto_5
    and-int/lit8 v13, v0, 0x40

    .line 61
    if-eqz v13, :cond_6

    .line 63
    iget-boolean v13, v1, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move/from16 v13, p12

    .line 68
    :goto_6
    and-int/lit16 v14, v0, 0x80

    .line 70
    if-eqz v14, :cond_7

    .line 72
    iget v14, v1, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move/from16 v14, p13

    .line 77
    :goto_7
    and-int/lit16 v0, v0, 0x200

    .line 79
    if-eqz v0, :cond_8

    .line 81
    move-wide/from16 p1, v2

    .line 83
    iget-wide v2, v1, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 85
    move-wide/from16 v16, v2

    .line 87
    move-wide/from16 v2, p1

    .line 89
    :goto_8
    move-object/from16 v15, p14

    .line 91
    goto :goto_9

    .line 92
    :cond_8
    move-wide/from16 v16, p15

    .line 94
    goto :goto_8

    .line 95
    :goto_9
    invoke-virtual/range {v1 .. v17}, Landroidx/compose/ui/input/pointer/f0;->h(JJJZJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;

    .line 98
    move-result-object v0

    .line 99
    return-object v0
.end method

.method public static synthetic k(Landroidx/compose/ui/input/pointer/f0;JJJZFJJZIJILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p17

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-boolean v8, v0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v9, v1, 0x10

    .line 43
    if-eqz v9, :cond_4

    .line 45
    iget v9, v0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move/from16 v9, p8

    .line 50
    :goto_4
    and-int/lit8 v10, v1, 0x20

    .line 52
    if-eqz v10, :cond_5

    .line 54
    iget-wide v10, v0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v10, p9

    .line 59
    :goto_5
    and-int/lit8 v12, v1, 0x40

    .line 61
    if-eqz v12, :cond_6

    .line 63
    iget-wide v12, v0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v12, p11

    .line 68
    :goto_6
    and-int/lit16 v14, v1, 0x80

    .line 70
    if-eqz v14, :cond_7

    .line 72
    iget-boolean v14, v0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move/from16 v14, p13

    .line 77
    :goto_7
    and-int/lit16 v15, v1, 0x100

    .line 79
    if-eqz v15, :cond_8

    .line 81
    iget v15, v0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move/from16 v15, p14

    .line 86
    :goto_8
    and-int/lit16 v1, v1, 0x200

    .line 88
    if-eqz v1, :cond_9

    .line 90
    move-wide/from16 v16, v2

    .line 92
    iget-wide v1, v0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 94
    move-wide/from16 p16, v1

    .line 96
    move-wide/from16 p2, v16

    .line 98
    :goto_9
    move-object/from16 p1, v0

    .line 100
    move-wide/from16 p4, v4

    .line 102
    move-wide/from16 p6, v6

    .line 104
    move/from16 p8, v8

    .line 106
    move/from16 p9, v9

    .line 108
    move-wide/from16 p10, v10

    .line 110
    move-wide/from16 p12, v12

    .line 112
    move/from16 p14, v14

    .line 114
    move/from16 p15, v15

    .line 116
    goto :goto_a

    .line 117
    :cond_9
    move-wide/from16 p16, p15

    .line 119
    move-wide/from16 p2, v2

    .line 121
    goto :goto_9

    .line 122
    :goto_a
    invoke-virtual/range {p1 .. p17}, Landroidx/compose/ui/input/pointer/f0;->j(JJJZFJJZIJ)Landroidx/compose/ui/input/pointer/f0;

    .line 125
    move-result-object v0

    .line 126
    return-object v0
.end method

.method public static synthetic m(Landroidx/compose/ui/input/pointer/f0;JJJZFJJZILjava/util/List;JFJILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p21

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-boolean v8, v0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v9, v1, 0x10

    .line 43
    if-eqz v9, :cond_4

    .line 45
    iget v9, v0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move/from16 v9, p8

    .line 50
    :goto_4
    and-int/lit8 v10, v1, 0x20

    .line 52
    if-eqz v10, :cond_5

    .line 54
    iget-wide v10, v0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v10, p9

    .line 59
    :goto_5
    and-int/lit8 v12, v1, 0x40

    .line 61
    if-eqz v12, :cond_6

    .line 63
    iget-wide v12, v0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v12, p11

    .line 68
    :goto_6
    and-int/lit16 v14, v1, 0x80

    .line 70
    if-eqz v14, :cond_7

    .line 72
    iget-boolean v14, v0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move/from16 v14, p13

    .line 77
    :goto_7
    and-int/lit16 v15, v1, 0x100

    .line 79
    if-eqz v15, :cond_8

    .line 81
    iget v15, v0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move/from16 v15, p14

    .line 86
    :goto_8
    move-wide/from16 v16, v2

    .line 88
    and-int/lit16 v2, v1, 0x200

    .line 90
    if-eqz v2, :cond_9

    .line 92
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 95
    move-result-object v2

    .line 96
    goto :goto_9

    .line 97
    :cond_9
    move-object/from16 v2, p15

    .line 99
    :goto_9
    and-int/lit16 v3, v1, 0x400

    .line 101
    move-object/from16 p1, v2

    .line 103
    if-eqz v3, :cond_a

    .line 105
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 107
    goto :goto_a

    .line 108
    :cond_a
    move-wide/from16 v2, p16

    .line 110
    :goto_a
    move-wide/from16 p2, v2

    .line 112
    and-int/lit16 v2, v1, 0x800

    .line 114
    if-eqz v2, :cond_b

    .line 116
    iget v2, v0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 118
    goto :goto_b

    .line 119
    :cond_b
    move/from16 v2, p18

    .line 121
    :goto_b
    and-int/lit16 v1, v1, 0x1000

    .line 123
    if-eqz v1, :cond_c

    .line 125
    move/from16 p4, v2

    .line 127
    iget-wide v1, v0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 129
    move/from16 p19, p4

    .line 131
    move-wide/from16 p20, v1

    .line 133
    :goto_c
    move-object/from16 p16, p1

    .line 135
    move-wide/from16 p17, p2

    .line 137
    move-object/from16 p1, v0

    .line 139
    move-wide/from16 p4, v4

    .line 141
    move-wide/from16 p6, v6

    .line 143
    move/from16 p8, v8

    .line 145
    move/from16 p9, v9

    .line 147
    move-wide/from16 p10, v10

    .line 149
    move-wide/from16 p12, v12

    .line 151
    move/from16 p14, v14

    .line 153
    move/from16 p15, v15

    .line 155
    move-wide/from16 p2, v16

    .line 157
    goto :goto_d

    .line 158
    :cond_c
    move-wide/from16 p20, p19

    .line 160
    move/from16 p19, v2

    .line 162
    goto :goto_c

    .line 163
    :goto_d
    invoke-virtual/range {p1 .. p21}, Landroidx/compose/ui/input/pointer/f0;->l(JJJZFJJZILjava/util/List;JFJ)Landroidx/compose/ui/input/pointer/f0;

    .line 166
    move-result-object v0

    .line 167
    return-object v0
.end method

.method public static synthetic o(Landroidx/compose/ui/input/pointer/f0;JJJZFJJZILjava/util/List;JILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p18

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-boolean v8, v0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v9, v1, 0x10

    .line 43
    if-eqz v9, :cond_4

    .line 45
    iget v9, v0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move/from16 v9, p8

    .line 50
    :goto_4
    and-int/lit8 v10, v1, 0x20

    .line 52
    if-eqz v10, :cond_5

    .line 54
    iget-wide v10, v0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v10, p9

    .line 59
    :goto_5
    and-int/lit8 v12, v1, 0x40

    .line 61
    if-eqz v12, :cond_6

    .line 63
    iget-wide v12, v0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v12, p11

    .line 68
    :goto_6
    and-int/lit16 v14, v1, 0x80

    .line 70
    if-eqz v14, :cond_7

    .line 72
    iget-boolean v14, v0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    move/from16 v14, p13

    .line 77
    :goto_7
    and-int/lit16 v15, v1, 0x100

    .line 79
    if-eqz v15, :cond_8

    .line 81
    iget v15, v0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 83
    goto :goto_8

    .line 84
    :cond_8
    move/from16 v15, p14

    .line 86
    :goto_8
    move-wide/from16 v16, v2

    .line 88
    and-int/lit16 v2, v1, 0x200

    .line 90
    if-eqz v2, :cond_9

    .line 92
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 95
    move-result-object v2

    .line 96
    goto :goto_9

    .line 97
    :cond_9
    move-object/from16 v2, p15

    .line 99
    :goto_9
    and-int/lit16 v1, v1, 0x400

    .line 101
    if-eqz v1, :cond_a

    .line 103
    move-object/from16 p1, v2

    .line 105
    iget-wide v1, v0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 107
    move-object/from16 p16, p1

    .line 109
    move-wide/from16 p17, v1

    .line 111
    :goto_a
    move-object/from16 p1, v0

    .line 113
    move-wide/from16 p4, v4

    .line 115
    move-wide/from16 p6, v6

    .line 117
    move/from16 p8, v8

    .line 119
    move/from16 p9, v9

    .line 121
    move-wide/from16 p10, v10

    .line 123
    move-wide/from16 p12, v12

    .line 125
    move/from16 p14, v14

    .line 127
    move/from16 p15, v15

    .line 129
    move-wide/from16 p2, v16

    .line 131
    goto :goto_b

    .line 132
    :cond_a
    move-wide/from16 p17, p16

    .line 134
    move-object/from16 p16, v2

    .line 136
    goto :goto_a

    .line 137
    :goto_b
    invoke-virtual/range {p1 .. p18}, Landroidx/compose/ui/input/pointer/f0;->n(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;

    .line 140
    move-result-object v0

    .line 141
    return-object v0
.end method

.method public static synthetic q()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "use isConsumed and consume() pair of methods instead"
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final A()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 3
    return v0
.end method

.method public final B()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 3
    return-wide v0
.end method

.method public final C()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 3
    return v0
.end method

.method public final D()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 3
    return-wide v0
.end method

.method public final E()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 3
    return v0
.end method

.method public final F()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 3
    return-wide v0
.end method

.method public final G()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 3
    return v0
.end method

.method public final H()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 3
    return-wide v0
.end method

.method public final J()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 12
    if-nez v0, :cond_2

    .line 14
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 16
    if-eqz v0, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    return v0

    .line 21
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 22
    return v0
.end method

.method public final K(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    return-void
.end method

.method public final L(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 3
    return-void
.end method

.method public final M(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 3
    return-void
.end method

.method public final N(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 3
    return-void
.end method

.method public final a()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 8
    iput-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 10
    return-void

    .line 11
    :cond_0
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 16
    :cond_1
    return-void
.end method

.method public final b(JJJZJJZLandroidx/compose/ui/input/pointer/d;IJ)Landroidx/compose/ui/input/pointer/f0;
    .locals 25
    .param p13    # Landroidx/compose/ui/input/pointer/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption has been deprecated. Use copy() instead without `consumed` parameter to create a shallow copy or a constructor to create a new PointerInputChange"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "copy(id, currentTime, currentPosition, currentPressed, previousTime, previousPosition, previousPressed, type, scrollDelta)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    iget v9, v0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 7
    invoke-virtual/range {p13 .. p13}, Landroidx/compose/ui/input/pointer/d;->a()Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_1

    .line 13
    invoke-virtual/range {p13 .. p13}, Landroidx/compose/ui/input/pointer/d;->c()Z

    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_0
    move v15, v2

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    const/4 v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 28
    move-result-object v17

    .line 29
    iget v2, v0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 31
    iget-wide v3, v0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 33
    iget-wide v5, v0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 35
    move/from16 v8, p7

    .line 37
    move-wide/from16 v10, p8

    .line 39
    move-wide/from16 v12, p10

    .line 41
    move/from16 v14, p12

    .line 43
    move/from16 v16, p14

    .line 45
    move-wide/from16 v18, p15

    .line 47
    move/from16 v20, v2

    .line 49
    move-wide/from16 v21, v3

    .line 51
    move-wide/from16 v23, v5

    .line 53
    move-wide/from16 v2, p1

    .line 55
    move-wide/from16 v4, p3

    .line 57
    move-wide/from16 v6, p5

    .line 59
    invoke-direct/range {v1 .. v24}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJ)V

    .line 62
    iget-boolean v2, v0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 64
    iput-boolean v2, v1, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 66
    iget-boolean v2, v0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 68
    iput-boolean v2, v1, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 70
    return-object v1
.end method

.method public final synthetic d(JJJZJJZLandroidx/compose/ui/input/pointer/d;I)Landroidx/compose/ui/input/pointer/f0;
    .locals 25
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use another copy() method with scrollDelta parameter instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "copy(id,currentTime, currentPosition, currentPressed, previousTime,previousPosition, previousPressed, consumed, type, this.scrollDelta)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    iget v9, v0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 7
    invoke-virtual/range {p13 .. p13}, Landroidx/compose/ui/input/pointer/d;->a()Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_1

    .line 13
    invoke-virtual/range {p13 .. p13}, Landroidx/compose/ui/input/pointer/d;->c()Z

    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_0
    move v15, v2

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    const/4 v2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 28
    move-result-object v17

    .line 29
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 31
    iget v4, v0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 33
    iget-wide v5, v0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 35
    iget-wide v7, v0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 37
    move-wide/from16 v10, p8

    .line 39
    move-wide/from16 v12, p10

    .line 41
    move/from16 v14, p12

    .line 43
    move/from16 v16, p14

    .line 45
    move-wide/from16 v18, v2

    .line 47
    move/from16 v20, v4

    .line 49
    move-wide/from16 v21, v5

    .line 51
    move-wide/from16 v23, v7

    .line 53
    move-wide/from16 v2, p1

    .line 55
    move-wide/from16 v4, p3

    .line 57
    move-wide/from16 v6, p5

    .line 59
    move/from16 v8, p7

    .line 61
    invoke-direct/range {v1 .. v24}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJ)V

    .line 64
    iget-boolean v2, v0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 66
    iput-boolean v2, v1, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 68
    iget-boolean v2, v0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 70
    iput-boolean v2, v1, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 72
    return-object v1
.end method

.method public final f(JJJZJJZIJ)Landroidx/compose/ui/input/pointer/f0;
    .locals 19
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget v9, v1, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 8
    move-result-object v16

    .line 9
    move-wide/from16 v2, p1

    .line 11
    move-wide/from16 v4, p3

    .line 13
    move-wide/from16 v6, p5

    .line 15
    move/from16 v8, p7

    .line 17
    move-wide/from16 v10, p8

    .line 19
    move-wide/from16 v12, p10

    .line 21
    move/from16 v14, p12

    .line 23
    move/from16 v15, p13

    .line 25
    move-wide/from16 v17, p14

    .line 27
    invoke-virtual/range {v1 .. v18}, Landroidx/compose/ui/input/pointer/f0;->n(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;

    .line 30
    move-result-object v0

    .line 31
    iget-object v2, v1, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 33
    if-nez v2, :cond_0

    .line 35
    move-object v2, v1

    .line 36
    :cond_0
    iput-object v2, v0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 38
    return-object v0
.end method

.method public final h(JJJZJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;
    .locals 19
    .param p14    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZJJZI",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;J)",
            "Landroidx/compose/ui/input/pointer/f0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget v9, v1, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 5
    move-wide/from16 v2, p1

    .line 7
    move-wide/from16 v4, p3

    .line 9
    move-wide/from16 v6, p5

    .line 11
    move/from16 v8, p7

    .line 13
    move-wide/from16 v10, p8

    .line 15
    move-wide/from16 v12, p10

    .line 17
    move/from16 v14, p12

    .line 19
    move/from16 v15, p13

    .line 21
    move-object/from16 v16, p14

    .line 23
    move-wide/from16 v17, p15

    .line 25
    invoke-virtual/range {v1 .. v18}, Landroidx/compose/ui/input/pointer/f0;->n(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;

    .line 28
    move-result-object v0

    .line 29
    iget-object v2, v1, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 31
    if-nez v2, :cond_0

    .line 33
    move-object v2, v1

    .line 34
    :cond_0
    iput-object v2, v0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 36
    return-object v0
.end method

.method public final j(JJJZFJJZIJ)Landroidx/compose/ui/input/pointer/f0;
    .locals 25
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 8
    move-result-object v17

    .line 9
    iget v2, v0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 11
    iget-wide v3, v0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 13
    iget-wide v5, v0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 15
    const/4 v15, 0x0

    .line 16
    move/from16 v8, p7

    .line 18
    move/from16 v9, p8

    .line 20
    move-wide/from16 v10, p9

    .line 22
    move-wide/from16 v12, p11

    .line 24
    move/from16 v14, p13

    .line 26
    move/from16 v16, p14

    .line 28
    move-wide/from16 v18, p15

    .line 30
    move/from16 v20, v2

    .line 32
    move-wide/from16 v21, v3

    .line 34
    move-wide/from16 v23, v5

    .line 36
    move-wide/from16 v2, p1

    .line 38
    move-wide/from16 v4, p3

    .line 40
    move-wide/from16 v6, p5

    .line 42
    invoke-direct/range {v1 .. v24}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJ)V

    .line 45
    iget-object v2, v0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 47
    if-nez v2, :cond_0

    .line 49
    move-object v2, v0

    .line 50
    :cond_0
    iput-object v2, v1, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 52
    return-object v1
.end method

.method public final l(JJJZFJJZILjava/util/List;JFJ)Landroidx/compose/ui/input/pointer/f0;
    .locals 25
    .param p15    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZFJJZI",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;JFJ)",
            "Landroidx/compose/ui/input/pointer/f0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    iget-wide v2, v0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 7
    const/4 v15, 0x0

    .line 8
    move-wide/from16 v4, p3

    .line 10
    move-wide/from16 v6, p5

    .line 12
    move/from16 v8, p7

    .line 14
    move/from16 v9, p8

    .line 16
    move-wide/from16 v10, p9

    .line 18
    move-wide/from16 v12, p11

    .line 20
    move/from16 v14, p13

    .line 22
    move/from16 v16, p14

    .line 24
    move-object/from16 v17, p15

    .line 26
    move-wide/from16 v18, p16

    .line 28
    move/from16 v20, p18

    .line 30
    move-wide/from16 v21, p19

    .line 32
    move-wide/from16 v23, v2

    .line 34
    move-wide/from16 v2, p1

    .line 36
    invoke-direct/range {v1 .. v24}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJ)V

    .line 39
    iget-object v2, v0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 41
    if-nez v2, :cond_0

    .line 43
    move-object v2, v0

    .line 44
    :cond_0
    iput-object v2, v1, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 46
    return-object v1
.end method

.method public final n(JJJZFJJZILjava/util/List;J)Landroidx/compose/ui/input/pointer/f0;
    .locals 25
    .param p15    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZFJJZI",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;J)",
            "Landroidx/compose/ui/input/pointer/f0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    iget v2, v0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 7
    iget-wide v3, v0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 9
    iget-wide v5, v0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 11
    const/4 v15, 0x0

    .line 12
    move/from16 v8, p7

    .line 14
    move/from16 v9, p8

    .line 16
    move-wide/from16 v10, p9

    .line 18
    move-wide/from16 v12, p11

    .line 20
    move/from16 v14, p13

    .line 22
    move/from16 v16, p14

    .line 24
    move-object/from16 v17, p15

    .line 26
    move-wide/from16 v18, p16

    .line 28
    move/from16 v20, v2

    .line 30
    move-wide/from16 v21, v3

    .line 32
    move-wide/from16 v23, v5

    .line 34
    move-wide/from16 v2, p1

    .line 36
    move-wide/from16 v4, p3

    .line 38
    move-wide/from16 v6, p5

    .line 40
    invoke-direct/range {v1 .. v24}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZILjava/util/List;JFJJ)V

    .line 43
    iget-object v2, v0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 45
    if-nez v2, :cond_0

    .line 47
    move-object v2, v0

    .line 48
    :cond_0
    iput-object v2, v1, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 50
    return-object v1
.end method

.method public final p()Landroidx/compose/ui/input/pointer/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->r:Landroidx/compose/ui/input/pointer/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/input/pointer/d;

    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/ui/input/pointer/d;-><init>(Landroidx/compose/ui/input/pointer/f0;)V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->r:Landroidx/compose/ui/input/pointer/d;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->r:Landroidx/compose/ui/input/pointer/d;

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 17
    return-object v0
.end method

.method public final r()Landroidx/compose/ui/input/pointer/f0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->q:Landroidx/compose/ui/input/pointer/f0;

    .line 3
    return-object v0
.end method

.method public final s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->o:Z

    .line 3
    return v0
.end method

.method public final t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/pointer/f0;->m:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PointerInputChange(id="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 10
    invoke-static {v1, v2}, Landroidx/compose/ui/input/pointer/e0;->g(J)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", uptimeMillis="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->b:J

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", position="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 34
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    const-string v1, ", pressed="

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget-boolean v1, p0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    const-string v1, ", pressure="

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    iget v1, p0, Landroidx/compose/ui/input/pointer/f0;->e:F

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 61
    const-string v1, ", previousUptimeMillis="

    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->f:J

    .line 68
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 71
    const-string v1, ", previousPosition="

    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->g:J

    .line 78
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    const-string v1, ", previousPressed="

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    iget-boolean v1, p0, Landroidx/compose/ui/input/pointer/f0;->h:Z

    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 95
    const-string v1, ", isConsumed="

    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 103
    move-result v1

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 107
    const-string v1, ", type="

    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    iget v1, p0, Landroidx/compose/ui/input/pointer/f0;->i:I

    .line 114
    invoke-static {v1}, Landroidx/compose/ui/input/pointer/t0;->k(I)Ljava/lang/String;

    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    const-string v1, ", historical="

    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    const-string v1, ", scrollDelta="

    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->j:J

    .line 140
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    const-string v1, ", scaleFactor="

    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    iget v1, p0, Landroidx/compose/ui/input/pointer/f0;->k:F

    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 157
    const-string v1, ", panOffset="

    .line 159
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    iget-wide v1, p0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 164
    invoke-static {v1, v2}, Lo0/g;->z(J)Ljava/lang/String;

    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    const/16 v1, 0x29

    .line 173
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 176
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    move-result-object v0

    .line 180
    return-object v0
.end method

.method public final u()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->a:J

    .line 3
    return-wide v0
.end method

.method public final v()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->n:J

    .line 3
    return-wide v0
.end method

.method public final w()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->l:J

    .line 3
    return-wide v0
.end method

.method public final x()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/pointer/f0;->c:J

    .line 3
    return-wide v0
.end method

.method public final y()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->p:Z

    .line 3
    return v0
.end method

.method public final z()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/input/pointer/f0;->d:Z

    .line 3
    return v0
.end method
