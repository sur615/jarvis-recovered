.class public final Lh/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc/b;


# instance fields
.field public final synthetic a:Lh/i;


# direct methods
.method public constructor <init>(Lh/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh/h;->a:Lh/i;

    return-void
.end method


# virtual methods
.method public final a(Lb/o;)V
    .locals 2

    iget-object p1, p0, Lh/h;->a:Lh/i;

    invoke-virtual {p1}, Lh/i;->m()Lh/p;

    move-result-object v0

    invoke-virtual {v0}, Lh/p;->a()V

    iget-object p1, p1, Lb/o;->e:Lm0/e;

    iget-object p1, p1, Lm0/e;->b:Lm0/d;

    const-string v1, "androidx:appcompat"

    invoke-virtual {p1, v1}, Lm0/d;->c(Ljava/lang/String;)Landroid/os/Bundle;

    invoke-virtual {v0}, Lh/p;->d()V

    return-void
.end method
