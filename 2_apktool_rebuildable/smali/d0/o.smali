.class public final Ld0/o;
.super Ld0/s;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ld0/t;


# direct methods
.method public constructor <init>(Ld0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld0/o;->a:Ld0/t;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Ld0/o;->a:Ld0/t;

    iget-object v1, v0, Ld0/t;->Q:Lm0/e;

    invoke-virtual {v1}, Lm0/e;->a()V

    invoke-static {v0}, Landroidx/lifecycle/Y;->d(Lm0/f;)V

    return-void
.end method
