.class public final Lx2/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/d;


# static fields
.field public static final b:Lx2/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lx2/t;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lx2/t;->b:Lx2/t;

    return-void
.end method


# virtual methods
.method public final getContext()Lb2/i;
    .locals 1

    sget-object v0, Lb2/j;->b:Lb2/j;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 0

    return-void
.end method
