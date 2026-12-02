.class public final Lx2/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/e;


# instance fields
.field public final b:Lv2/u;


# direct methods
.method public constructor <init>(Lv2/u;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx2/A;->b:Lv2/u;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lb2/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lx2/A;->b:Lv2/u;

    check-cast v0, Lv2/t;

    iget-object v0, v0, Lv2/t;->e:Lv2/e;

    invoke-interface {v0, p2, p1}, Lv2/x;->c(Lb2/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
