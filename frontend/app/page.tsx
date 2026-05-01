import { MythboundExperience } from "@/components/mythbound-experience";
import { getJourneys, getWorldMap } from "@/lib/api";

export default async function Home() {
  const [worlds, pilotMap] = await Promise.all([getJourneys(), getWorldMap("asoiaf")]);

  return <MythboundExperience pilotMap={pilotMap} worlds={worlds} />;
}

