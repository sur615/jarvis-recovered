.class public final synthetic Lv2/f;
.super Lkotlin/jvm/internal/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# static fields
.field public static final b:Lv2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v6, Lv2/f;

    const-string v4, "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;"

    const/4 v5, 0x1

    const/4 v1, 0x2

    const-class v2, Lv2/g;

    const-string v3, "createSegment"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/h;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v6, Lv2/f;->b:Lv2/f;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    move-object v3, p2

    check-cast v3, Lv2/n;

    sget-object p1, Lv2/g;->a:Lv2/n;

    new-instance p1, Lv2/n;

    iget-object v4, v3, Lv2/n;->e:Lv2/e;

    invoke-static {v4}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    const/4 v5, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v5}, Lv2/n;-><init>(JLv2/n;Lv2/e;I)V

    return-object p1
.end method
