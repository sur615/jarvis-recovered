.class public final Lb/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;
.implements Lb/c;


# instance fields
.field public final b:Landroidx/lifecycle/x;

.field public final c:LQ1/H;

.field public d:Lb/x;

.field public final synthetic e:Lb/z;


# direct methods
.method public constructor <init>(Lb/z;Landroidx/lifecycle/x;LQ1/H;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "onBackPressedCallback"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lb/w;->e:Lb/z;

    iput-object p2, p0, Lb/w;->b:Landroidx/lifecycle/x;

    iput-object p3, p0, Lb/w;->c:LQ1/H;

    invoke-virtual {p2, p0}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 9

    sget-object p1, Landroidx/lifecycle/n;->ON_START:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_0

    iget-object v2, p0, Lb/w;->e:Lb/z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, Lb/w;->c:LQ1/H;

    const-string p2, "onBackPressedCallback"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p2, v2, Lb/z;->b:LY1/g;

    invoke-virtual {p2, p1}, LY1/g;->h(Ljava/lang/Object;)V

    new-instance p2, Lb/x;

    invoke-direct {p2, v2, p1}, Lb/x;-><init>(Lb/z;LQ1/H;)V

    iget-object v0, p1, LQ1/H;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lb/z;->e()V

    new-instance v8, Lb/y;

    const-string v5, "updateEnabledCallbacks()V"

    const/4 v6, 0x0

    const/4 v1, 0x0

    const-class v3, Lb/z;

    const-string v4, "updateEnabledCallbacks"

    const/4 v7, 0x1

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Lb/y;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iput-object v8, p1, LQ1/H;->c:Lkotlin/jvm/internal/h;

    iput-object p2, p0, Lb/w;->d:Lb/x;

    goto :goto_0

    :cond_0
    sget-object p1, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_1

    iget-object p1, p0, Lb/w;->d:Lb/x;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lb/x;->cancel()V

    goto :goto_0

    :cond_1
    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_2

    invoke-virtual {p0}, Lb/w;->cancel()V

    :cond_2
    :goto_0
    return-void
.end method

.method public final cancel()V
    .locals 1

    iget-object v0, p0, Lb/w;->b:Landroidx/lifecycle/x;

    invoke-virtual {v0, p0}, Landroidx/lifecycle/x;->f(Landroidx/lifecycle/u;)V

    iget-object v0, p0, Lb/w;->c:LQ1/H;

    iget-object v0, v0, LQ1/H;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb/w;->d:Lb/x;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/x;->cancel()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lb/w;->d:Lb/x;

    return-void
.end method
