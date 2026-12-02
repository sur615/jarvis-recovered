.class public final LQ1/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:LQ1/V;


# direct methods
.method public synthetic constructor <init>(LQ1/V;I)V
    .locals 0

    iput p2, p0, LQ1/K;->b:I

    iput-object p1, p0, LQ1/K;->c:LQ1/V;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LQ1/K;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    iget-object p2, p0, LQ1/K;->c:LQ1/V;

    iget-object p2, p2, LQ1/V;->k:Lw2/v;

    invoke-virtual {p2, p1}, Lw2/v;->g(Ljava/lang/Object;)V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1

    :pswitch_0
    check-cast p1, LX1/j;

    iget-object p1, p0, LQ1/K;->c:LQ1/V;

    iget-object p1, p1, LQ1/V;->o:Lw2/q;

    const-string v0, "Wake word detected"

    invoke-virtual {p1, v0, p2}, Lw2/q;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    :goto_0
    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, LQ1/K;->c:LQ1/V;

    iget-object v0, v0, LQ1/V;->o:Lw2/q;

    invoke-virtual {v0, p1, p2}, Lw2/q;->a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object p1, LX1/j;->a:LX1/j;

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
