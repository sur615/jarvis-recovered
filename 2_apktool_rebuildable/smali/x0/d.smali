.class public final Lx0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll0/d;


# direct methods
.method public constructor <init>(Landroid/content/ContextWrapper;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ll0/d;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Ll0/d;-><init>(I)V

    iput-object p1, v0, Ll0/d;->c:Ljava/lang/Object;

    iput-object v0, p0, Lx0/d;->a:Ll0/d;

    return-void
.end method
