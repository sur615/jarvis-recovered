.class public final LC2/k;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LC2/k;->b:I

    iput-object p2, p0, LC2/k;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lk2/a;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LC2/k;->b:I

    .line 2
    check-cast p1, Lkotlin/jvm/internal/j;

    iput-object p1, p0, LC2/k;->c:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, LC2/k;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC2/k;->c:Ljava/lang/Object;

    check-cast v0, Lp0/i;

    iget-object v1, v0, Lp0/i;->c:Ljava/lang/String;

    new-instance v1, Lp0/h;

    new-instance v2, Lp0/e;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const/4 v3, 0x0

    iput-object v3, v2, Lp0/e;->a:Lp0/d;

    iget-object v3, v0, Lp0/i;->c:Ljava/lang/String;

    iget-object v4, v0, Lp0/i;->d:Lo0/d;

    iget-object v5, v0, Lp0/i;->b:Landroid/content/Context;

    invoke-direct {v1, v5, v3, v2, v4}, Lp0/h;-><init>(Landroid/content/Context;Ljava/lang/String;Lp0/e;Lo0/d;)V

    iget-boolean v0, v0, Lp0/i;->f:Z

    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    return-object v1

    :pswitch_0
    iget-object v0, p0, LC2/k;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/lifecycle/i0;

    invoke-static {v0}, Landroidx/lifecycle/Y;->f(Landroidx/lifecycle/i0;)Landroidx/lifecycle/a0;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LC2/k;->c:Ljava/lang/Object;

    check-cast v0, LG2/m;

    iget-object v0, v0, LG2/m;->e:LC2/l;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, LC2/l;->a()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/Certificate;

    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v3, v2}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1

    :pswitch_2
    :try_start_0
    iget-object v0, p0, LC2/k;->c:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/internal/j;

    invoke-interface {v0}, Lk2/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    sget-object v0, LY1/r;->b:LY1/r;

    :goto_1
    return-object v0

    :pswitch_3
    iget-object v0, p0, LC2/k;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
