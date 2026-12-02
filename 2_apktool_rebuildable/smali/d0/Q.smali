.class public final Ld0/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/j;
.implements Lm0/f;
.implements Landroidx/lifecycle/i0;


# instance fields
.field public final b:Ld0/t;

.field public final c:Landroidx/lifecycle/h0;

.field public d:Landroidx/lifecycle/x;

.field public e:Lm0/e;


# direct methods
.method public constructor <init>(Ld0/t;Landroidx/lifecycle/h0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Ld0/Q;->d:Landroidx/lifecycle/x;

    iput-object v0, p0, Ld0/Q;->e:Lm0/e;

    iput-object p1, p0, Ld0/Q;->b:Ld0/t;

    iput-object p2, p0, Ld0/Q;->c:Landroidx/lifecycle/h0;

    return-void
.end method


# virtual methods
.method public final a()Lg0/c;
    .locals 5

    iget-object v0, p0, Ld0/Q;->b:Ld0/t;

    invoke-virtual {v0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    :goto_0
    instance-of v2, v1, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_1

    instance-of v2, v1, Landroid/app/Application;

    if-eqz v2, :cond_0

    check-cast v1, Landroid/app/Application;

    goto :goto_1

    :cond_0
    check-cast v1, Landroid/content/ContextWrapper;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_1
    new-instance v2, Lg0/c;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Lg0/c;-><init>(I)V

    iget-object v3, v2, Lg0/b;->a:Ljava/io/Serializable;

    check-cast v3, Ljava/util/LinkedHashMap;

    if-eqz v1, :cond_2

    sget-object v4, Landroidx/lifecycle/e0;->d:LU0/e;

    invoke-interface {v3, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    sget-object v1, Landroidx/lifecycle/Y;->a:LU0/e;

    invoke-interface {v3, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Landroidx/lifecycle/Y;->b:LU0/e;

    invoke-interface {v3, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, Ld0/t;->g:Landroid/os/Bundle;

    if-eqz v0, :cond_3

    sget-object v1, Landroidx/lifecycle/Y;->c:LU0/e;

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    return-object v2
.end method

.method public final b()Lm0/d;
    .locals 1

    invoke-virtual {p0}, Ld0/Q;->f()V

    iget-object v0, p0, Ld0/Q;->e:Lm0/e;

    iget-object v0, v0, Lm0/e;->b:Lm0/d;

    return-object v0
.end method

.method public final c(Landroidx/lifecycle/n;)V
    .locals 1

    iget-object v0, p0, Ld0/Q;->d:Landroidx/lifecycle/x;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/x;->d(Landroidx/lifecycle/n;)V

    return-void
.end method

.method public final d()Landroidx/lifecycle/h0;
    .locals 1

    invoke-virtual {p0}, Ld0/Q;->f()V

    iget-object v0, p0, Ld0/Q;->c:Landroidx/lifecycle/h0;

    return-object v0
.end method

.method public final e()Landroidx/lifecycle/x;
    .locals 1

    invoke-virtual {p0}, Ld0/Q;->f()V

    iget-object v0, p0, Ld0/Q;->d:Landroidx/lifecycle/x;

    return-object v0
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, Ld0/Q;->d:Landroidx/lifecycle/x;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/lifecycle/x;

    invoke-direct {v0, p0}, Landroidx/lifecycle/x;-><init>(Landroidx/lifecycle/v;)V

    iput-object v0, p0, Ld0/Q;->d:Landroidx/lifecycle/x;

    new-instance v0, Lm0/e;

    invoke-direct {v0, p0}, Lm0/e;-><init>(Lm0/f;)V

    iput-object v0, p0, Ld0/Q;->e:Lm0/e;

    invoke-virtual {v0}, Lm0/e;->a()V

    invoke-static {p0}, Landroidx/lifecycle/Y;->d(Lm0/f;)V

    :cond_0
    return-void
.end method
