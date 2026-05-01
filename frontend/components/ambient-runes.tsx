"use client";

import { Canvas, useFrame } from "@react-three/fiber";
import { useMemo, useRef } from "react";
import * as THREE from "three";

function RuneShard({ index }: { index: number }) {
  const ref = useRef<THREE.Mesh>(null);
  const position = useMemo<[number, number, number]>(() => {
    const column = (index % 7) - 3;
    const row = Math.floor(index / 7) - 2;
    return [column * 1.35, row * 0.9, -2 - (index % 3) * 0.55];
  }, [index]);

  useFrame((state, delta) => {
    if (!ref.current) {
      return;
    }
    ref.current.rotation.x += delta * 0.18;
    ref.current.rotation.z += delta * 0.11;
    ref.current.position.y = position[1] + Math.sin(state.clock.elapsedTime * 0.6 + index) * 0.08;
  });

  return (
    <mesh ref={ref} position={position}>
      <octahedronGeometry args={[0.08, 0]} />
      <meshStandardMaterial color={index % 2 === 0 ? "#8aa0b8" : "#b08a32"} emissive="#31445a" emissiveIntensity={0.28} />
    </mesh>
  );
}

export function AmbientRunes() {
  return (
    <div className="ambient-runes" aria-hidden="true">
      <Canvas camera={{ position: [0, 0, 5], fov: 52 }}>
        <ambientLight intensity={0.65} />
        <pointLight position={[2, 3, 4]} intensity={1.4} color="#d7c08a" />
        {Array.from({ length: 28 }).map((_, index) => (
          <RuneShard key={index} index={index} />
        ))}
      </Canvas>
    </div>
  );
}

