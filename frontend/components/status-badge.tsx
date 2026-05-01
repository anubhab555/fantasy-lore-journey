import { ArrowRight, CheckCircle2, Circle, Pause, ScrollText, Star } from "lucide-react";
import type { ComponentType } from "react";
import type { EntryStatus } from "@/types";

const labels: Record<EntryStatus, string> = {
  WISHLIST: "Wishlist",
  OWNED: "Owned",
  NOT_STARTED: "Not started",
  IN_PROGRESS: "In progress",
  PAUSED: "Paused",
  COMPLETED: "Completed"
};

const icons: Record<EntryStatus, ComponentType<{ size?: number }>> = {
  WISHLIST: Star,
  OWNED: ScrollText,
  NOT_STARTED: Circle,
  IN_PROGRESS: ArrowRight,
  PAUSED: Pause,
  COMPLETED: CheckCircle2
};

export function StatusBadge({ status }: { status: EntryStatus }) {
  const Icon = icons[status];

  return (
    <span className={`status-badge status-${status.toLowerCase().replace("_", "-")}`}>
      <Icon size={15} />
      {labels[status]}
    </span>
  );
}
